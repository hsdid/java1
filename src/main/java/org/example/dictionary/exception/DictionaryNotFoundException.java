package org.example.dictionary.exception;

import org.example.exception.NotFoundException;

public class DictionaryNotFoundException extends NotFoundException {
    public DictionaryNotFoundException(String message) {
        super(message);
    }
}
