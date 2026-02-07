package com.example.studentSB.service;

import com.example.studentSB.Repository.CommentRepository;
import com.example.studentSB.Repository.UserRepository;
import com.example.studentSB.data.Comment;
import com.example.studentSB.data.User;
import com.example.studentSB.request_response.CommentRequest;
import com.example.studentSB.service.serviceInterfaces.CommentsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
public class CommentService implements CommentsService {
    private final UserRepository userRepository;
    private final ObjectMapper mapper;
    private final CommentRepository commentRepository;
    public Comment addComment(CommentRequest commentRequest){
        User user = userRepository.findById(commentRequest.getUserid()).orElseThrow();
        Comment comment = mapper.convertValue(commentRequest,Comment.class);
        comment.setUser(user);

        return commentRepository.save(comment);
    }
    public Comment getComment(Long commentId){
        return commentRepository.findById(commentId).orElseThrow();
    }
}
