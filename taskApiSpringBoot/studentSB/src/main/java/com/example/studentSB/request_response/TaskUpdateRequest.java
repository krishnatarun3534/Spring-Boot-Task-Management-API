package com.example.studentSB.request_response;

import lombok.Data;

@Data
public class TaskUpdateRequest {
    private Long taksId;
    private String newTask;
}
