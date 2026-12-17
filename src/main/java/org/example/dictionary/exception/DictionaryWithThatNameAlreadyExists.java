package org.example.dictionary.exception;

public class DictionaryWithThatNameAlreadyExists extends RuntimeException {
    public DictionaryWithThatNameAlreadyExists(String message) {
        super(message);
    }
}
