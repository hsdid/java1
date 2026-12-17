package org.example.dictionary.service;

import lombok.AllArgsConstructor;
import org.example.dictionary.dto.DictionaryRequest;
import org.example.dictionary.dto.DictionaryResponse;
import org.example.dictionary.dto.DictionaryValueResponse;
import org.example.dictionary.exception.DictionaryNotFoundException;
import org.example.dictionary.exception.DictionaryWithThatNameAlreadyExists;
import org.example.dictionary.exception.NotUniqueDictionaryValuesException;
import org.example.dictionary.model.Dictionary;
import org.example.dictionary.model.DictionaryValue;
import org.example.dictionary.repository.DictionaryRepository;
import org.example.dictionary.repository.DictionaryValueRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
public class DictionaryService {

    private final DictionaryRepository dictionaryRepository;
    private final DictionaryValueRepository dictionaryValueRepository;
    // dodawanie slownika
    // dodawanie wartosci do slownika
    // usuwanie slownika razem z wartosciami
    // chcemy zrobic soft delete czyli np mamy pole deleted domysplnie na false, a jak usuniemy to zmieniamy na true i chcemy tez wyszukiwac jedynie nieusuniete


    @Transactional
    public DictionaryResponse createDictionary(DictionaryRequest request) {
        if (dictionaryRepository.existsByName(request.name())) {
            throw new DictionaryWithThatNameAlreadyExists("Dictionary with that name already exists.");
        }

        try {
            Dictionary dictionary = dictionaryRepository.saveAndFlush(
                    new Dictionary(request.name(), request.launchValues())
            );

            return DictionaryResponse.from(dictionary);

        } catch (DataIntegrityViolationException e) {
            throw new DictionaryWithThatNameAlreadyExists(
                    "Dictionary with that name already exists."
            );
        }
    }

    @Transactional
    public DictionaryValueResponse addDictionaryValue(Integer dictionaryId, List<String> values) {
        if (values == null || values.isEmpty()) {
            throw new IllegalArgumentException("Dictionary values is required");
        }

        Dictionary dictionary = dictionaryRepository.findByIdAndDeletedFalse(
                dictionaryId).orElseThrow(() -> new DictionaryNotFoundException("Dictionary does not exists"));

        if (values.stream().distinct().count()
                != values.size()) {
            throw new NotUniqueDictionaryValuesException(
                    "Duplicate values in request."
            );
        }

        List<DictionaryValue> valuesToSave = values.stream()
                .map(value -> new DictionaryValue(value, dictionary))
                .toList();

        try {
            List<DictionaryValue> savedValues = dictionaryValueRepository.saveAllAndFlush(valuesToSave);

            return new DictionaryValueResponse(
                    DictionaryResponse.from(dictionary),
                    savedValues
                            .stream()
                            .map(org.example.dictionary.dto.DictionaryValue::from)
                            .toList()
            );
        } catch (DataIntegrityViolationException e) {
            throw new NotUniqueDictionaryValuesException("Values must be unique per dictionary.");
        }
    }

    @Transactional
    @CacheEvict(cacheNames = "dictionaries", key = "#id")
    public void softDeleteDictionary(Integer id) {
        dictionaryRepository.deleteDictionaryByIdById(id);
        dictionaryValueRepository.deleteDictionaryValueByDictionaryId(id);
//        dictionaryRepository.deleteById(dictionaryId);
//        if (dictionaryId == null) {
//            throw new IllegalArgumentException("Dictionary does not exist");
//        }
//
//        Dictionary dictionary = dictionaryRepository
//                .findByIdAndDeletedFalse(dictionaryId)
//                .orElseThrow(() ->
//                        new DictionaryNotFoundException(
//                                "Dictionary does not exists"
//                        )
//                );
//
//        dictionary.markAsDeleted();
    }

    @Transactional(readOnly = true)
    public List<DictionaryResponse> getDictionaries() {
        return dictionaryRepository.findAllByDeletedFalse()
                .stream().
                map(DictionaryResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<DictionaryValueResponse> getDictionariesValues() {
        return dictionaryRepository.findAllActiveDictionariesWithValues()
                .stream()
                .map(dictionary -> new DictionaryValueResponse(
                        DictionaryResponse.from(dictionary),
                        dictionary.getValues()
                                .stream()
                                .map(org.example.dictionary.dto.DictionaryValue::from)
                                .toList()

                ))
                .toList();
    }

    @Transactional(readOnly = true)
    @Cacheable(cacheNames = "dictionaries", key = "#id")
    public Dictionary getDictionaryById(int id) {
        return dictionaryRepository.findByIdWithValues(id).orElseThrow();
    }
}
