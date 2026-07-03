package com.example.springlibraryapp.repository;

import com.example.springlibraryapp.model.Category;
import java.util.List;
import java.util.Optional;

public interface CategoryRepository {
    List<Category> findAll();
    Optional<Category> findById(Long id);
    int save(Category category);
    int update(Category category);
    int deleteById(Long id);
}
