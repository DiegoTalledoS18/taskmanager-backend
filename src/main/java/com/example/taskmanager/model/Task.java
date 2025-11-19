package com.example.taskmanager.model;

import jakarta.persistence.*;//para la JPA
import lombok.*;

@Entity//indica que se tome como entidad en base de datos
@Table(name = "tasks")//table name
@Getter @Setter//hacen los getters y setters del modelo
@NoArgsConstructor @AllArgsConstructor//constructures automaticos
@Builder//patron builder para crear objetos de manera mas limpia
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String description;

    private boolean completed;

    // Luego agregaremos user_id cuando implementemos User
}

