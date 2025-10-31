package com.yashasvigodra.blog.Service.Implementation;

import com.yashasvigodra.blog.Entities.Comment;
import com.yashasvigodra.blog.Entities.Post;
import com.yashasvigodra.blog.Entities.User;
import com.yashasvigodra.blog.Exceptions.ResourceNotFoundException;
import com.yashasvigodra.blog.Repository.CommentRepo;
import com.yashasvigodra.blog.Repository.PostRepo;
import com.yashasvigodra.blog.Repository.UserRepo;
import com.yashasvigodra.blog.Service.CommentService;
import com.yashasvigodra.blog.payloads.CommentDto;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class CommentServiceImpl implements CommentService {

    @Autowired
    private PostRepo postRepo;
    @Autowired
    private CommentRepo commentRepo;
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private ModelMapper modelMapper;


    @Override
    public CommentDto createComment(CommentDto commentDto, Integer postId, Integer userId) {
        User user =this.userRepo.findById(userId).orElseThrow(()->new ResourceNotFoundException("User","User Id",userId));
        Post post=this.postRepo.findById(postId).orElseThrow(()->new ResourceNotFoundException("Post", "post Id", postId));
        Comment comment=this.modelMapper.map(commentDto,Comment.class);
        comment.setPost(post);
        comment.setUser(user);
        Comment savedComment=this.commentRepo.save(comment);

        return this.modelMapper.map(savedComment,CommentDto.class);
    }

    @Override
    public void deleteComment(Integer commentId) {
        Comment com=this.commentRepo.findById(commentId).orElseThrow(()-> new ResourceNotFoundException("Comment","Comment Id", commentId));
        this.commentRepo.delete(com);

    }
}
