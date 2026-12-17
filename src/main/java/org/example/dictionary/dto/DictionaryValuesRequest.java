package org.example.dictionary.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record DictionaryValuesRequest(
        @NotNull Integer dictionaryId,
        @NotEmpty List<@NotBlank @Size(max = 255) String> values
) {
}
