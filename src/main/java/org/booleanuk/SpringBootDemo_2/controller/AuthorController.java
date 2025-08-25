package org.booleanuk.SpringBootDemo_2.controller;

import org.apache.catalina.connector.Response;
import org.booleanuk.SpringBootDemo_2.controller.dto.AuthorCreateDto;
import org.booleanuk.SpringBootDemo_2.model.pojo.Author;
import org.booleanuk.SpringBootDemo_2.model.repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/author")
public class AuthorController {

    // @Autowired
    private AuthorRepository authorRepository;

    public AuthorController() {

        authorRepository = new AuthorRepository();
    }

    @GetMapping
    public ResponseEntity<List<Author>> getAuthors() {

        return ResponseEntity.ok(authorRepository.getAll());
    }

    @GetMapping("{id}")
    public ResponseEntity<Author> getAuthorById(@PathVariable int id) {

        try {

            return ResponseEntity.ok(authorRepository.getById(id));
        } catch (Exception e) {

//            throw new ResponseStatusException(
//                    HttpStatus.NOT_FOUND, "Not found"
//            );
        }

        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public void createAuthor(
            @RequestBody AuthorCreateDto authorCreateDto
            ) {

        authorRepository.createAuthor(new Author(authorCreateDto));
    }
}