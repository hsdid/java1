package org.example.inheritance.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.dictionary.model.DictionaryValue;

import java.time.LocalDate;

@Entity
@DiscriminatorValue("EMPLOYEE")
@Getter
@Setter
@NoArgsConstructor
public class Employee extends Person {

    private String position;
    private int salary;

    public Employee(String name,
                    int age,
                    Gender gender,
                    LocalDate birthDate,
                    DictionaryValue country,
                    String position,
                    int salary
    ) {
        super(age, name, gender, birthDate, country);
        this.position = position;
        this.salary = salary;
    }
}
