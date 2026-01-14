package com.taskmanager.taskmanager.repository;

import com.taskmanager.taskmanager.models.entity.Task;
import com.taskmanager.taskmanager.models.enums.Priority;
import com.taskmanager.taskmanager.models.enums.Status;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long > {

    List<Task> findByStatus(Status status);

    List<Task> findByPriority(Priority priority);


}
