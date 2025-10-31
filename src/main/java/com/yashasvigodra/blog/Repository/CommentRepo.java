package com.yashasvigodra.blog.Repository;

import com.yashasvigodra.blog.Entities.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepo extends JpaRepository<Comment,Integer> {
}
