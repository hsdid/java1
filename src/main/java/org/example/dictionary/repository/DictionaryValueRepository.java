package org.example.dictionary.repository;

import org.example.dictionary.model.DictionaryValue;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DictionaryValueRepository extends JpaRepository<DictionaryValue, Integer> {

    Optional<DictionaryValue> findByDictionaryNameAndValue(String dictionaryName, String value);
}
