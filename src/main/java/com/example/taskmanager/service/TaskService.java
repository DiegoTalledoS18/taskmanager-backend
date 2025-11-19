package com.example.taskmanager.service;

import com.example.taskmanager.dto.TaskRequestDto;
import com.example.taskmanager.dto.TaskResponseDto;
import java.util.List;

public interface TaskService {

    TaskResponseDto createTask(TaskRequestDto dto);

    TaskResponseDto getTaskById(Long id);

    List<TaskResponseDto> getAllTasks();

    TaskResponseDto updateTask(Long id, TaskRequestDto dto);

    void deleteTask(Long id);
}
