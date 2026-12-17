package org.example.inheritance.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.dictionary.model.DictionaryValue;

import java.time.LocalDate;

@Entity
@DiscriminatorValue("TEACHER")
@Getter
@Setter
@NoArgsConstructor
public class Teacher extends Person {
    private String specialization;
    private int salary;

    public Teacher(String name,
                   int age,
                   Gender gender,
                   LocalDate birthDate,
                   DictionaryValue country,
                   String specialization,
                   int salary
    ) {
        super(age, name, gender, birthDate, country);
        this.specialization = specialization;
        this.salary = salary;
    }
}
