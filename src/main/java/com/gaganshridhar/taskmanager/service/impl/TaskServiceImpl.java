package com.gaganshridhar.taskmanager.service.impl;

import com.gaganshridhar.taskmanager.dto.TaskRequest;
import com.gaganshridhar.taskmanager.dto.TaskResponse;
import com.gaganshridhar.taskmanager.entity.Task;
import com.gaganshridhar.taskmanager.entity.User;
import com.gaganshridhar.taskmanager.repository.TaskRepository;
import com.gaganshridhar.taskmanager.repository.UserRepository;
import com.gaganshridhar.taskmanager.service.TaskService;
import com.gaganshridhar.taskmanager.exception.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public TaskServiceImpl(TaskRepository taskRepository, UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    @Override
    public TaskResponse createTask(Long userId, TaskRequest taskRequest) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Task task = new Task();

        task.setTitle(taskRequest.getTitle());
        task.setDescription(taskRequest.getDescription());
        task.setDeadline(taskRequest.getDeadline());
        task.setUser(user);
        task.setCompleted(false);

        Task savedTask = taskRepository.save(task);

        return convertToResponse(savedTask);
    }

    @Override
    public List<TaskResponse> getAllTasks(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return taskRepository.findByUser(user)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    @Override
    public TaskResponse getTaskById(Long userId, Long taskId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));

        if (!task.getUser().getId().equals(user.getId())) {
            throw new ResourceNotFoundException("Task not found");
        }

        return convertToResponse(task);
    }

    @Override
    public TaskResponse updateTask(Long userId, Long taskId, TaskRequest taskRequest) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));

        if (!task.getUser().getId().equals(user.getId())) {
            throw new ResourceNotFoundException("Task not found");
        }

        task.setTitle(taskRequest.getTitle());
        task.setDescription(taskRequest.getDescription());
        task.setDeadline(taskRequest.getDeadline());

        Task updatedTask = taskRepository.save(task);

        return convertToResponse(updatedTask);
    }

    @Override
    public void deleteTask(Long userId, Long taskId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));

        if (!task.getUser().getId().equals(user.getId())) {
            throw new ResourceNotFoundException("Task not found");
        }

        taskRepository.delete(task);
    }

    @Override
    public List<TaskResponse> searchTasks(Long userId, String keyword) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return taskRepository
                .findByUserAndTitleContainingIgnoreCase(user, keyword)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    @Override
    public List<TaskResponse> getTasksByDeadline(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return taskRepository.findByUserOrderByDeadlineAsc(user)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    @Override
    public List<TaskResponse> getTasksByNewest(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return taskRepository.findByUserOrderByCreatedAtDesc(user)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    private TaskResponse convertToResponse(Task task) {

        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getDeadline(),
                task.getCreatedAt(),
                task.isCompleted()
        );
    }
}