package org.example.dictionary.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.EntityManager;
import org.example.Main;
import org.example.dictionary.dto.DictionaryRequest;
import org.example.dictionary.dto.DictionaryResponse;
import org.example.dictionary.model.Dictionary;
import org.example.dictionary.repository.DictionaryRepository;
import org.example.dictionary.repository.DictionaryValueRepository;
import org.hibernate.Session;
import org.hibernate.stat.Statistics;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = Main.class)
@AutoConfigureMockMvc
@ActiveProfiles("test")
class DictionaryControllerTest {

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private MockMvc postman;

    @Autowired
    private DictionaryRepository dictionaryRepository;

    @Autowired
    private DictionaryValueRepository dictionaryValueRepository;

    @Autowired
    private EntityManager entityManager;

    @Test
    void shouldDeleteDictionaryWithValues() throws Exception {
        Session session = entityManager.unwrap(Session.class);
        Statistics statistics = session.getSessionFactory().getStatistics();
        statistics.setStatisticsEnabled(true);
        Set<String> testValues = Set.of("test values 1", "test value 2", "test value 3");

        DictionaryRequest request = new DictionaryRequest("test dictionary", testValues);

        System.out.println("------------SEKCJA 0--------------------");
        String json = objectMapper.writeValueAsString(request);

        String contentAsString = postman.perform(post("/api/v1/dictionaries")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        System.out.println("------------SEKCJA 1--------------------");

        DictionaryResponse dictionaryResponse = objectMapper.readValue(contentAsString, DictionaryResponse.class);

        Dictionary beforeDeleted = dictionaryRepository.findByIdWithValues(dictionaryResponse.id()).get();

        System.out.println("------------SEKCJA 2--------------------");
        statistics.clear();
        postman.perform(delete("/api/v1/dictionaries/" + dictionaryResponse.id()))
                .andExpect(status().isNoContent());
        Assertions.assertEquals(2, statistics.getPrepareStatementCount(), "podczas usuwnia powinne byc wykonane dokladnie dwa updejty");
        System.out.println("------------SEKCJA 3--------------------");

        assertFalse(dictionaryRepository.existsById(beforeDeleted.getId()));
        beforeDeleted.getValues().stream().forEach(value -> assertFalse(dictionaryValueRepository.existsById(value.getId())));
    }

    // dopisac testy na tworzeni
    // sprawdzic jak sie zachowa dodawanie z dwaoma takimi samymi wartosciami itp, sprawdzic przypadki brzegowe
    // dostosowac testy kontrolerow, zeby wszystkie przechodzily i sprawwdzic czy sa ok
}