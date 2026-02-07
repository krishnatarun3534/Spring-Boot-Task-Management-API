package com.example.studentSB.controller;

import com.example.studentSB.data.Task;
import com.example.studentSB.request_response.TaskUpdateResponse;
import com.example.studentSB.request_response.TaskRequest;
import com.example.studentSB.request_response.TaskUpdateRequest;
import com.example.studentSB.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/task")
@RequiredArgsConstructor
@Slf4j
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    public ResponseEntity<Task> createTaskUser(@RequestBody TaskRequest taskRequest){
        return ResponseEntity.status(HttpStatus.CREATED).body(taskService.addTaskUser(taskRequest));
    }



    @GetMapping
    public ResponseEntity<List<Task>> getAllTask() {
        return ResponseEntity.ok(taskService.getAllTask());
    }

    @GetMapping("/{taskId}")
    public ResponseEntity<Task> getTask(@PathVariable Long taskId) {
        return ResponseEntity.ok(taskService.getTaskById(taskId));
    }

    @PutMapping
    public ResponseEntity<TaskUpdateResponse> updateTask(
            @RequestBody @Valid TaskUpdateRequest request) {
        return ResponseEntity.ok(taskService.updateTask(request));
    }

    @DeleteMapping("/{taskId}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long taskId) {
        taskService.delete(taskId);
        return ResponseEntity.noContent().build();
    }

    //    @PostMapping
//    public ResponseEntity<Task> addTask(@RequestBody @Valid Task task) {
//        return ResponseEntity.status(HttpStatus.CREATED)
//                .body(taskService.createTask(task));
//    }

}
