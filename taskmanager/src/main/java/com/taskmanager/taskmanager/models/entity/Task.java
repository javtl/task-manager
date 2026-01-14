package com.taskmanager.taskmanager.models.entity;

import com.taskmanager.taskmanager.models.enums.Priority;
import com.taskmanager.taskmanager.models.enums.Status;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "tasks")
@Data
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(length = 2000)
    private String description;

    private LocalDateTime createDate;

    private LocalDateTime endDate;

    private Status status;

    private Priority priority;

}
