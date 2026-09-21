package com.gaganshridhar.taskmanager.service;

import com.gaganshridhar.taskmanager.dto.TaskRequest;
import com.gaganshridhar.taskmanager.dto.TaskResponse;

import java.util.List;

public interface TaskService {

    TaskResponse createTask(Long userId, TaskRequest taskRequest);

    List<TaskResponse> getAllTasks(Long userId);

    TaskResponse getTaskById(Long userId, Long taskId);

    TaskResponse updateTask(Long userId, Long taskId, TaskRequest taskRequest);

    void deleteTask(Long userId, Long taskId);

    List<TaskResponse> searchTasks(Long userId, String keyword);

    List<TaskResponse> getTasksByDeadline(Long userId);

    List<TaskResponse> getTasksByNewest(Long userId);

}