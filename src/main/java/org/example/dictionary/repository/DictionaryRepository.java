package org.example.dictionary.repository;

import org.example.dictionary.model.Dictionary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface DictionaryRepository extends JpaRepository<Dictionary, Integer> {
    boolean existsByName(String name);

    List<Dictionary> findAllByDeletedFalse();

    @Modifying
    @Query("update Dictionary d set d.deleted = true where d.id = :id")
    int softDelete(@Param("id") Integer id);

    @Query("select d from Dictionary d left join fetch d.values where d.deleted = false ")
    List<Dictionary> findAllActiveDictionariesWithValues();

    Optional<Dictionary> findByIdAndDeletedFalse(Integer id);

    @Query("select d from Dictionary d left join fetch d.values where d.id = ?1")
    Optional<Dictionary> findByIdWithValues(int id);

    @Modifying
    @Query("update Dictionary d set d.deleted = true where d.id = ?1")
    void deleteDictionaryByIdById(Integer dictionaryId);
}
