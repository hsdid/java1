package org.example.dictionary.dto;

import java.util.List;

public record DictionaryValueResponse(DictionaryResponse dictionary, List<DictionaryValue> values) {

}
