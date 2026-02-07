package com.example.studentSB.request_response;

import lombok.Data;

@Data
public class CommentRequest {
    private String text;
    private Long userid;
}
