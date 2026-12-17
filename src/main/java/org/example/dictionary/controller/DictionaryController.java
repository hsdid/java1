package org.example.dictionary.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.example.dictionary.dto.DictionaryRequest;
import org.example.dictionary.dto.DictionaryResponse;
import org.example.dictionary.dto.DictionaryValueResponse;
import org.example.dictionary.dto.DictionaryValuesRequest;
import org.example.dictionary.service.DictionaryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/dictionaries")
@AllArgsConstructor
public class DictionaryController {
    private final DictionaryService dictionaryService;

    @PostMapping
    public ResponseEntity<DictionaryResponse> createDictionary(@Valid @RequestBody DictionaryRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(dictionaryService.createDictionary(request));
    }

    @PostMapping("/values")
    public ResponseEntity<DictionaryValueResponse> addDictionaryValue(@Valid @RequestBody DictionaryValuesRequest request) {
        return ResponseEntity.ok(dictionaryService.addDictionaryValue(request.dictionaryId(), request.values()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DictionaryResponse> getDictionaryById(@PathVariable int id) {
        return ResponseEntity.ok(DictionaryResponse.from(dictionaryService.getDictionaryById(id)));
    }



    @GetMapping
    public ResponseEntity<List<DictionaryResponse>> getDictionaries() {
        return ResponseEntity.ok(dictionaryService.getDictionaries());
    }

    @GetMapping("/values")
    public ResponseEntity<List<DictionaryValueResponse>> getDictionariesValues() {
        return ResponseEntity.ok(dictionaryService.getDictionariesValues());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void softDeleteBook(@PathVariable Integer id) {
        dictionaryService.softDeleteDictionary(id);
    }
}
