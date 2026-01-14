package com.taskmanager.taskmanager.models.dto;

import com.taskmanager.taskmanager.models.enums.Priority;
import com.taskmanager.taskmanager.models.enums.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TaskRequest {

    @NotBlank
    private String title;

    private String description;

    private LocalDateTime endDate;

    @NotNull
    private Status status;

    @NotNull
    private Priority priority;

}
