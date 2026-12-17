package org.example.dictionary.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.Set;

public record DictionaryRequest(@NotBlank @Size(min = 1, max = 255) String name, Set<String> launchValues) {
}
