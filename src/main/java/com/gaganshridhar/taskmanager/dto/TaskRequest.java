package com.gaganshridhar.taskmanager.dto;

import java.time.LocalDate;

public class TaskRequest {

    private String title;

    private String description;

    private LocalDate deadline;

    public TaskRequest() {
    }

    public TaskRequest(String title, String description, LocalDate deadline) {
        this.title = title;
        this.description = description;
        this.deadline = deadline;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }
}