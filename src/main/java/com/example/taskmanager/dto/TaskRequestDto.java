package com.example.taskmanager.dto;

import lombok.*;

@Data
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class TaskRequestDto {
    private String title;
    private String description;
    private boolean completed;
}
