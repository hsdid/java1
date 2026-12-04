package org.example.inheritance.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class PersonResponse {

    private int id;
    private String name;
    private int age;
    private String country;

}
