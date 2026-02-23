package com.sainadha.expense.service;

import com.sainadha.expense.exception.*;
import com.sainadha.expense.model.Category;
import com.sainadha.expense.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public Category createCategory(Category category) {
        if (categoryRepository.existsByNameIgnoreCase(category.getName()))
            throw new BusinessException("Category '" + category.getName() + "' already exists");
        return categoryRepository.save(category);
    }

    public List<Category> getAllCategories() { return categoryRepository.findAll(); }

    public Category getCategoryById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));
    }

    public Category updateCategory(Long id, Category updated) {
        Category category = getCategoryById(id);
        category.setName(updated.getName());
        category.setDescription(updated.getDescription());
        category.setColor(updated.getColor());
        return categoryRepository.save(category);
    }

    public void deleteCategory(Long id) {
        categoryRepository.delete(getCategoryById(id));
    }
}
