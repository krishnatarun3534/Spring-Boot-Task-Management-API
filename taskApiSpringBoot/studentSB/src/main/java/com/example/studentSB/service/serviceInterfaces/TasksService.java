package com.example.studentSB.service.serviceInterfaces;

import com.example.studentSB.data.Task;
import com.example.studentSB.request_response.TaskRequest;
import com.example.studentSB.request_response.TaskUpdateRequest;
import com.example.studentSB.request_response.TaskUpdateResponse;

import java.util.List;

public interface TasksService {
    public Task getTaskById(Long taskId);
    List<Task> getAllTask();
    TaskUpdateResponse updateTask(TaskUpdateRequest request);
    void delete(Long taskId);
    Task addTaskUser(TaskRequest taskRequest);
}
