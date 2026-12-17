package org.example.service;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.example.dictionary.model.Dictionary;
import org.example.dictionary.model.DictionaryValue;
import org.example.dictionary.repository.DictionaryRepository;
import org.example.model.Author;
import org.example.model.Book;
import org.example.repository.AuthorRepository;
import org.example.repository.BookRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Profile("no-liquibase")
@RequiredArgsConstructor
public class DataLoader {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final DictionaryRepository dictionaryRepository;

    @PostConstruct
    public void init() {
        Author a1 = authorRepository.saveAndFlush(new Author("Adam", "Adamski", 1900, 2000));
        Author a2 = authorRepository.saveAndFlush(new Author("Ewelina", "Damianska", 1900, 2000));
        bookRepository.saveAndFlush(new Book("Title1", "LEKTURA", true, a1, 100));
        bookRepository.saveAndFlush(new Book("Title2", "LEKTURA", true, a2, 100));
        bookRepository.saveAndFlush(new Book("Title3", "LEKTURA", true, a2, 100));

        Dictionary countries = new Dictionary("COUNTRIES");
        Dictionary positions = new Dictionary("JOB_POSITIONS");

        new DictionaryValue("Polska", countries);
        new DictionaryValue("Niemcy", countries);
        new DictionaryValue("Francja", countries);
        new DictionaryValue("Wielka Brytania", countries);

        new DictionaryValue("junior developer", positions);
        new DictionaryValue("mid developer", positions);
        new DictionaryValue("senior developer", positions);
        new DictionaryValue("devops", positions);

        dictionaryRepository.saveAllAndFlush(List.of(countries, positions));
    }
}
