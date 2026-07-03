package com.example.springlibraryapp.controller;

import com.example.springlibraryapp.model.Author;
import com.example.springlibraryapp.service.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {

    @Autowired
    private AuthorService authorService;

    @GetMapping
    public List<Author> getAllAuthors() {
        return authorService.getAllAuthors();
    }

    @PostMapping
    public void createAuthor(@RequestBody Author author) {
        authorService.createAuthor(author);
    }
}
