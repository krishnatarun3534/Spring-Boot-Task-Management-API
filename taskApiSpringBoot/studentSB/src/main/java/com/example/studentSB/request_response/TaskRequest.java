package com.example.studentSB.request_response;

import com.example.studentSB.enums.TaskStatus;
import lombok.Data;

@Data
public class TaskRequest {
    private String title;
    private String description;
    private TaskStatus taskStatus;
    private Long userId;
}
