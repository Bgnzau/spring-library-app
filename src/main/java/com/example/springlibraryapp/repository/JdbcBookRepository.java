package com.example.springlibraryapp.repository;

import com.example.springlibraryapp.model.Book;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper; // <-- L'import Spring pour le RowMapper
import org.springframework.stereotype.Repository;
import org.simpleflatmapper.jdbc.spring.JdbcTemplateMapperFactory;

import java.util.List;
import java.util.Optional;

@Repository
public class JdbcBookRepository implements BookRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private static final RowMapper<Book> bookRowMapper = JdbcTemplateMapperFactory
            .newInstance()
            .addKeys("id") 
            .newRowMapper(Book.class);

    private static final String SELECT_ALL_QUERY = 
        "SELECT b.id, b.title, " +
        "a.id as author_id, a.name as author_name, " +
        "c.id as category_id, c.name as category_name " +
        "FROM books b " +
        "JOIN authors a ON b.author_id = a.id " +
        "JOIN categories c ON b.category_id = c.id";

    @Override
    public List<Book> findAll() {
        return jdbcTemplate.query(SELECT_ALL_QUERY, bookRowMapper);
    }

    @Override
    public Optional<Book> findById(Long id) {
        String query = SELECT_ALL_QUERY + " WHERE b.id = ?";
        List<Book> results = jdbcTemplate.query(query, bookRowMapper, id);
        return results.stream().findFirst();
    }

    @Override
    public int save(Book book) {
        return jdbcTemplate.update(
            "INSERT INTO books (title, author_id, category_id) VALUES (?, ?, ?)",
            book.getTitle(), book.getAuthor().getId(), book.getCategory().getId()
        );
    }

    @Override
    public int update(Book book) {
        return jdbcTemplate.update(
            "UPDATE books SET title = ?, author_id = ?, category_id = ? WHERE id = ?",
            book.getTitle(), book.getAuthor().getId(), book.getCategory().getId(), book.getId()
        );
    }

    @Override
    public int deleteById(Long id) {
        return jdbcTemplate.update("DELETE FROM books WHERE id = ?", id);
    }
}