package com.example.studentSB.service;

import com.example.studentSB.Repository.TaskRepository;
import com.example.studentSB.Repository.UserRepository;
import com.example.studentSB.data.Task;
import com.example.studentSB.data.User;
import com.example.studentSB.request_response.TaskUpdateResponse;
import com.example.studentSB.request_response.TaskRequest;
import com.example.studentSB.request_response.TaskUpdateRequest;
import com.example.studentSB.service.serviceInterfaces.TasksService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService implements TasksService {

    private final UserRepository userRepository;
    private final TaskRepository taskRepository;
    private final ObjectMapper mapper;

    public Task createTask(Task task) {
        return taskRepository.save(task);
    }

    public List<Task> getAllTask() {
        return taskRepository.findAll();
    }

    public Task getTaskById(Long taskId) {
        return taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));
    }

    public TaskUpdateResponse updateTask(TaskUpdateRequest request) {
        Task task = getTaskById(request.getTaksId());

        TaskUpdateResponse response =
                mapper.convertValue(request, TaskUpdateResponse.class);

        response.setOldTask(task.getTitle());
        task.setTitle(request.getNewTask());

        taskRepository.save(task);
        return response;
    }

    public void delete(Long taskId) {
        taskRepository.deleteById(taskId);
    }
    public Task addTaskUser(TaskRequest taskRequest){
        User user = userRepository.findById(taskRequest.getUserId()).orElseThrow();

        Task task = mapper.convertValue(taskRequest,Task.class);
        task.setUser(user);

        taskRepository.save(task);

        return task;

    }
}

