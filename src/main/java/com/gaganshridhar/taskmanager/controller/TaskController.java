
package com.gaganshridhar.taskmanager.controller;

import com.gaganshridhar.taskmanager.dto.TaskRequest;
import com.gaganshridhar.taskmanager.dto.TaskResponse;
import com.gaganshridhar.taskmanager.service.TaskService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // Create a new task
    @PostMapping
    public ResponseEntity<TaskResponse> createTask(
            @RequestParam Long userId,
            @RequestBody TaskRequest taskRequest) {

        TaskResponse response =
                taskService.createTask(userId, taskRequest);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Retrieve all tasks belonging to a user
    @GetMapping
    public List<TaskResponse> getAllTasks(
            @RequestParam Long userId) {

        return taskService.getAllTasks(userId);
    }

    // Retrieve a specific task
    @GetMapping("/{id}")
    public TaskResponse getTaskById(
            @RequestParam Long userId,
            @PathVariable Long id) {

        return taskService.getTaskById(userId, id);
    }

    // Update an existing task
    @PutMapping("/{id}")
    public TaskResponse updateTask(
            @RequestParam Long userId,
            @PathVariable Long id,
            @RequestBody TaskRequest taskRequest) {

        return taskService.updateTask(userId, id, taskRequest);
    }

    // Delete a task
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(
            @RequestParam Long userId,
            @PathVariable Long id) {

        taskService.deleteTask(userId, id);

        return ResponseEntity.noContent().build();
    }

    // Search tasks by title
    @GetMapping("/search")
    public List<TaskResponse> searchTasks(
            @RequestParam Long userId,
            @RequestParam String keyword) {

        return taskService.searchTasks(userId, keyword);
    }

    // Sort tasks by deadline
    @GetMapping("/sort/deadline")
    public List<TaskResponse> getTasksByDeadline(
            @RequestParam Long userId) {

        return taskService.getTasksByDeadline(userId);
    }

    // Sort tasks by newest first
    @GetMapping("/sort/newest")
    public List<TaskResponse> getTasksByNewest(
            @RequestParam Long userId) {

        return taskService.getTasksByNewest(userId);
    }
}
