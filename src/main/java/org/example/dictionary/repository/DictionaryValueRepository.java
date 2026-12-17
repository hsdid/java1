package org.example.dictionary.repository;

import org.example.dictionary.model.DictionaryValue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface DictionaryValueRepository extends JpaRepository<DictionaryValue, Integer> {

    Optional<DictionaryValue> findByDictionaryNameAndDictionaryDeletedFalseAndValue(String dictionaryName, String value);

    @Modifying
    @Query("update DictionaryValue dv set dv.deleted = true where dv.dictionary.id = ?1")
    void deleteDictionaryValueByDictionaryId(Integer dictionaryId);
}
