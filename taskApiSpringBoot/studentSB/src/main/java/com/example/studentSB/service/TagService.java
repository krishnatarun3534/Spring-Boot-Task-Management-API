package com.example.studentSB.service;

import com.example.studentSB.Repository.TagRepository;
import com.example.studentSB.Repository.TaskRepository;
import com.example.studentSB.data.Tag;
import com.example.studentSB.data.Task;
import com.example.studentSB.service.serviceInterfaces.TagsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

@Service
@RequiredArgsConstructor
public class TagService implements TagsService {
    private final TagRepository tagRepository;
    private final TaskRepository taskRepository;
    public Tag addTag(Tag tag){
        return tagRepository.save(tag);
    }
    public Task addTaskToTag(Long taskId){
        Task task = taskRepository.findById(taskId).orElseThrow();
        List<Tag> tagList = tagRepository.findAll();
        task.setTagList(tagList);
        taskRepository.save(task);
        return task;
    }
    public String deletetask(Long tagId){
        Tag tag = tagRepository.findById(tagId).orElseThrow();
        tagRepository.delete(tag);
        boolean isPresent = taskRepository.existsById(tagId);
        if(isPresent){
            throw  new RuntimeException("Record has not deleted");
        }
        return "Record has been deleted";
    }
    public Tag getTaskById(Long tagId){
        Tag tag = tagRepository.findById(tagId).orElseThrow();
        return tag;
    }
}
