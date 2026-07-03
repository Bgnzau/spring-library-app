package com.example.springlibraryapp.repository;

import com.example.springlibraryapp.model.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper; 
import org.springframework.stereotype.Repository;
import org.simpleflatmapper.jdbc.spring.JdbcTemplateMapperFactory;

import java.util.List;
import java.util.Optional;

@Repository
public class JdbcCategoryRepository implements CategoryRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private static final RowMapper<Category> categoryRowMapper = JdbcTemplateMapperFactory
            .newInstance()
            .newRowMapper(Category.class);

    @Override
    public List<Category> findAll() {
        return jdbcTemplate.query("SELECT id, name FROM categories", categoryRowMapper);
    }

    @Override
    public Optional<Category> findById(Long id) {
        List<Category> results = jdbcTemplate.query("SELECT id, name FROM categories WHERE id = ?", categoryRowMapper, id);
        return results.stream().findFirst();
    }

    @Override
    public int save(Category category) {
        return jdbcTemplate.update("INSERT INTO categories (name) VALUES (?)", category.getName());
    }

    @Override
    public int update(Category category) {
        return jdbcTemplate.update("UPDATE categories SET name = ? WHERE id = ?", category.getName(), category.getId());
    }

    @Override
    public int deleteById(Long id) {
        return jdbcTemplate.update("DELETE FROM categories WHERE id = ?", id);
    }
}