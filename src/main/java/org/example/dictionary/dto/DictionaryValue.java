package org.example.dictionary.dto;

public record DictionaryValue(Integer id, String value) {
    public static DictionaryValue from(org.example.dictionary.model.DictionaryValue dictionaryValue) {
        return new DictionaryValue(
                dictionaryValue.getId(),
                dictionaryValue.getValue()
        );
    }
}
