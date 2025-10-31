package com.yashasvigodra.blog.Repository;

import com.yashasvigodra.blog.Entities.Category;
import com.yashasvigodra.blog.Entities.Post;
import com.yashasvigodra.blog.Entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.w3c.dom.stylesheets.LinkStyle;

import java.util.List;

public interface PostRepo extends JpaRepository<Post,Integer> {
    List<Post> findByUser(User user);
    List<Post> findByCategory(Category category);

    //searching
    List<Post> findByTitleContaining(String title);
}
