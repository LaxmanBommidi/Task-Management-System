package com.api.taskmanagement.services;

import com.api.taskmanagement.dto.TaskRequestDTO;
import com.api.taskmanagement.models.Task;

import java.util.List;

public interface TaskService {
    Task createTask(TaskRequestDTO taskRequestDTO);

    List<Task> getAllTasks() ;

    Task getTaskById(Long id);

    Task updateTask(TaskRequestDTO task,Long id);

    void deleteTask(Long id);
}
