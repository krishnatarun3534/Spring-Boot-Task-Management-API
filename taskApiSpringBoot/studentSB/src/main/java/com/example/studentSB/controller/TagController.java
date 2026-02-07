package com.example.studentSB.controller;

import com.example.studentSB.Repository.TagRepository;
import com.example.studentSB.data.Tag;
import com.example.studentSB.data.Task;
import com.example.studentSB.service.TagService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tag")
@RequiredArgsConstructor
public class TagController {
    private final TagService tagService;
    @PostMapping
    public ResponseEntity<Tag> createTag(@RequestBody Tag tag){
        return ResponseEntity.status(HttpStatus.CREATED).body(tagService.addTag(tag));
    }
    @GetMapping("/{tagId}")
    public ResponseEntity<Tag> getTaskById(@PathVariable Long tagId){
        return ResponseEntity.status(HttpStatus.CREATED).body(tagService.getTaskById(tagId));
    }
    @PostMapping("/{taskId}")
    public ResponseEntity<Task> addTaskToTag(@PathVariable Long taskId){
        return ResponseEntity.status(HttpStatus.CREATED).body(tagService.addTaskToTag(taskId));
    }
    @DeleteMapping("/{taskId}")
    public ResponseEntity<String> deletetaskById(@PathVariable Long tagId){
        return ResponseEntity.status(HttpStatus.OK).body(tagService.deletetask(tagId));
    }
}
