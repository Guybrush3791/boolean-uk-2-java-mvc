package org.booleanuk.SpringBootDemo_2.model.pojo;

import org.booleanuk.SpringBootDemo_2.controller.dto.AuthorCreateDto;

public class Author {

    private static int nextId = 1;

    private int id;

    private String name;
    private String email;

    public Author(String name, String email) {

        setId(nextId++);

        setName(name);
        setEmail(email);
    }
    public Author(AuthorCreateDto authorCreateDto) {

        this(authorCreateDto.getName(), authorCreateDto.getEmail());
    }

    public int getId() {

        return id;
    }
    public void setId(int id) {

        this.id = id;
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
