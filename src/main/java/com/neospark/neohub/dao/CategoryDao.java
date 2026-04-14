package com.neospark.neohub.dao;

import java.util.List;

import com.neospark.neohub.model.Category;

public interface CategoryDao {
    boolean addCategory(Category category);
    Category getCategoryById(int id);
    List<Category> getAllCategories();
    List<Category> getActiveCategories();
    boolean updateCategory(Category category);
    boolean deleteCategory(int id);
    boolean toggleStatus(int id, boolean isActive);
}