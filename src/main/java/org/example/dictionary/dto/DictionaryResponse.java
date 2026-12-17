package org.example.dictionary.dto;

import org.example.dictionary.model.Dictionary;
import org.example.dictionary.model.DictionaryValue;

import java.util.Set;
import java.util.stream.Collectors;

public record DictionaryResponse(Integer id, String name, Set<String> values, boolean deleted) {
    public static DictionaryResponse from(Dictionary dictionary) {
        return new DictionaryResponse(
                dictionary.getId(),
                dictionary.getName(),
                dictionary.getValues().stream().map(DictionaryValue::getValue).collect(Collectors.toSet()),
                dictionary.isDeleted()
        );
    }
}
