package com.yashasvigodra.blog.Service;

import com.yashasvigodra.blog.Entities.Category;
import com.yashasvigodra.blog.payloads.CategoryDto;
import com.yashasvigodra.blog.payloads.CategoryResponse;

import java.util.List;

public interface CategoryService {
    // we are using this interface concept for loose coupling so that we can change its implementation whenever we want
    //create
    CategoryDto createCategory(CategoryDto categoryDto);

    //update
    CategoryDto updateCategory(CategoryDto categoryDto , Integer categoryId);

    //delete // we dont have to write public interface ke andar methods hote h by default public ho jate h
    void deleteCategory(Integer CategoryId);

    //get
    CategoryDto getCategory(Integer categoryId);

    //getAll
    CategoryResponse getCategories(Integer pageNumber, Integer pageSize);



}
