package com.yashasvigodra.blog.Service;

import com.yashasvigodra.blog.payloads.CommentDto;

public interface CommentService {

    public CommentDto createComment(CommentDto commentDto, Integer postId, Integer userId);
    void deleteComment(Integer commentId);
}
