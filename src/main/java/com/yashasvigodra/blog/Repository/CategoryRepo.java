package com.yashasvigodra.blog.Repository;

import com.yashasvigodra.blog.Entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepo extends JpaRepository<Category, Integer> {

}
