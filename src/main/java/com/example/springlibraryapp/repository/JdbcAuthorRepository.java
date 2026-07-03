package com.example.springlibraryapp.repository;

import com.example.springlibraryapp.model.Author;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import org.simpleflatmapper.jdbc.spring.JdbcTemplateMapperFactory;

import java.util.List;
import java.util.Optional;

@Repository
public class JdbcAuthorRepository implements AuthorRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private static final RowMapper<Author> authorRowMapper = JdbcTemplateMapperFactory
            .newInstance()
            .newRowMapper(Author.class);

    @Override
    public List<Author> findAll() {
        return jdbcTemplate.query("SELECT id, name FROM authors", authorRowMapper);
    }

    @Override
    public Optional<Author> findById(Long id) {
        List<Author> results = jdbcTemplate.query("SELECT id, name FROM authors WHERE id = ?", authorRowMapper, id);
        return results.stream().findFirst();
    }

    @Override
    public int save(Author author) {
        return jdbcTemplate.update("INSERT INTO authors (name) VALUES (?) ", author.getName());
    }

    @Override
    public int update(Author author) {
        return jdbcTemplate.update("UPDATE authors SET name = ? WHERE id = ?", author.getName(), author.getId());
    }

    @Override
    public int deleteById(Long id) {
        return jdbcTemplate.update("DELETE FROM authors WHERE id = ?", id);
    }
}