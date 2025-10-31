package com.yashasvigodra.blog.Controller;


import com.yashasvigodra.blog.Entities.Comment;
import com.yashasvigodra.blog.Service.CommentService;
import com.yashasvigodra.blog.payloads.ApiResponse;
import com.yashasvigodra.blog.payloads.CommentDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/comments")
public class CommentController {

    @Autowired
    private CommentService commentService;

    @PostMapping("/post/{postId}/user/{userId}")
    public ResponseEntity<CommentDto> createComment(@RequestBody CommentDto comment,
                                                    @PathVariable Integer postId,
                                                    @PathVariable Integer userId){
        CommentDto createComment=this.commentService.createComment(comment,postId,userId);
        return new ResponseEntity<CommentDto>(createComment, HttpStatus.OK);



    }

    @DeleteMapping("/{commentId}")
    public ResponseEntity<ApiResponse> deleteComment(@PathVariable Integer commentId){
        this.commentService.deleteComment(commentId);
        return new ResponseEntity<ApiResponse>(new ApiResponse("Comment Deleted Successfully", true),HttpStatus.OK);


    }
}
