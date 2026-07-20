package com.gaganshridhar.taskmanager.repository;

import com.gaganshridhar.taskmanager.entity.Task;
import com.gaganshridhar.taskmanager.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByUser(User user);

    List<Task> findByUserAndTitleContainingIgnoreCase(User user, String title);

    List<Task> findByUserOrderByDeadlineAsc(User user);

    List<Task> findByUserOrderByCreatedAtDesc(User user);

}