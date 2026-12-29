package com.api.taskmanagement.services;

import com.api.taskmanagement.dto.TaskRequestDTO;
import com.api.taskmanagement.dto.TaskResponseDTO;
import com.api.taskmanagement.exception.ResourceNotFoundException;
import com.api.taskmanagement.models.Task;
import com.api.taskmanagement.repositories.TaskRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class TaskServiceImpl implements TaskService{

    private final TaskRepository taskRepository;

    // Constructor injection
    public TaskServiceImpl(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public Task createTask(TaskRequestDTO taskRequestDTO) {
        Task task = TaskRequestDTO.convertToTask(taskRequestDTO);

        return taskRepository.save(task);
    }

    @Override
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    @Override
    @Transactional
    public Task getTaskById(Long id) {
        Optional<Task> task = taskRepository.findById(id);
        return task.orElseThrow( () ->
                new ResourceNotFoundException("Task not found with id "+id));
    }

    @Override
    public Task updateTask(TaskRequestDTO taskRequestDTO, Long id) {
        Task task = taskRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Task not found with id "+id)
        );
        task.setTitle(taskRequestDTO.getTitle());
        task.setDescription(taskRequestDTO.getDescription());
        task.setStatus(taskRequestDTO.getStatus());



        return taskRepository.save(task);
    }

    @Override
    public void deleteTask(Long id) {
        Task task = taskRepository
                .findById(id)
                .orElseThrow(
                    () -> new ResourceNotFoundException("Task not found with id "+id));

        taskRepository.delete(task);

    }
}
