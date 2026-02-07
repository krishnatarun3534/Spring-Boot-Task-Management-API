package com.example.studentSB.controller;

import com.example.studentSB.data.Comment;
import com.example.studentSB.request_response.CommentRequest;
import com.example.studentSB.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/comment")
@RequiredArgsConstructor
public class CommentController {
    private final CommentService commentService;
    @PostMapping
    public ResponseEntity<Comment> createComment(@RequestBody CommentRequest commentRequest){
        return ResponseEntity.status(HttpStatus.CREATED).body(commentService.addComment(commentRequest));
    }
    @GetMapping("/{commentId}")
    public ResponseEntity<Comment> getCommentById(@PathVariable Long commentId){
        return ResponseEntity.status(HttpStatus.CREATED).body(commentService.getComment(commentId));
    }
}
