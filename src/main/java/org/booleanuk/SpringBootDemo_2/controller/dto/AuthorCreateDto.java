package org.booleanuk.SpringBootDemo_2.controller.dto;

import org.booleanuk.SpringBootDemo_2.model.pojo.Author;

public class AuthorCreateDto {

    private String name;
    private String email;

    public AuthorCreateDto() { }
    public AuthorCreateDto(String name, String email) {

        setName(name);
        setEmail(email);
    }

    public String getName() {

        return name;
    }
    public void setName(String name) {

        this.name = name;
    }

    public String getEmail() {

        return email;
    }
    public void setEmail(String email) {

        this.email = email;
    }
}
