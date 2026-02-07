package com.example.studentSB.request_response;

import lombok.Data;

@Data
public class TaskUpdateResponse {
    private String oldTask;
    private String newTask;
}

