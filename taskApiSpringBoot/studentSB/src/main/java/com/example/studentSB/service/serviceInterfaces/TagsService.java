package com.example.studentSB.service.serviceInterfaces;

import com.example.studentSB.data.Tag;
import com.example.studentSB.data.Task;

public interface TagsService {
    Tag addTag(Tag tag);
    Task addTaskToTag(Long taskId);
    String deletetask(Long tagId);
    Tag getTaskById(Long tagId);
}
