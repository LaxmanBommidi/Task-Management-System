package com.api.taskmanagement.controllers;

import com.api.taskmanagement.dto.TaskRequestDTO;
import com.api.taskmanagement.dto.TaskResponseDTO;
import com.api.taskmanagement.models.Task;
import com.api.taskmanagement.services.TaskService;
import com.api.taskmanagement.services.TaskServiceImpl;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // Create a new task
    @PostMapping("/new-task")
    public ResponseEntity<TaskResponseDTO> createTask(
            @Valid @RequestBody TaskRequestDTO taskRequestDTO) {

        Task task = taskService.createTask(taskRequestDTO);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(TaskResponseDTO.convertToResponseDto(task));
    }


    // Get all tasks
    @GetMapping
    public ResponseEntity<List<TaskResponseDTO>> getAllTasks() {

        List<TaskResponseDTO> tasks = taskService
                .getAllTasks()
                .stream()
                .map(TaskResponseDTO::convertToResponseDto)
                .toList();

        return ResponseEntity.ok(tasks);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> getTaskById(@PathVariable Long id) {

        Task task = taskService.getTaskById(id);

        return ResponseEntity
                .ok(TaskResponseDTO.convertToResponseDto(task));
    }

    // Update a task
    @PutMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> updateTask(
        @PathVariable Long id,
        @Valid @RequestBody TaskRequestDTO taskRequestDTO
    ) {
        Task task = taskService.updateTask(taskRequestDTO,id);

        return ResponseEntity.ok(TaskResponseDTO.convertToResponseDto(task));
    }

    // Delete a task
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask( @PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }

}
