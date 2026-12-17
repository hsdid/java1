package org.example.inheritance.model;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.dictionary.model.DictionaryValue;

import java.time.LocalDate;

@Entity
@DiscriminatorValue("STUDENT")
@Getter
@Setter
@NoArgsConstructor
public class Student extends Person {

    @Column(name = "std_group")
    private String group;
    private int scholarship;

    public Student(
            String name,
            int age,
            Gender gender,
            LocalDate birthDate,
            DictionaryValue country,
            String group,
            int scholarship
    ) {
        super(age, name, gender, birthDate, country);
        this.group = group;
        this.scholarship = scholarship;
    }

}
