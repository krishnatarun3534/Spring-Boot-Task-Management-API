package com.example.studentSB.service.serviceInterfaces;

import com.example.studentSB.data.Comment;
import com.example.studentSB.request_response.CommentRequest;

public interface CommentsService {
    Comment addComment(CommentRequest commentRequest);
    Comment getComment(Long commentId);
}
