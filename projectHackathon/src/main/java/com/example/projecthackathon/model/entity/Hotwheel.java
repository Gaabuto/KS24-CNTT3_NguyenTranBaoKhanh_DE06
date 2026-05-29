package com.example.projecthackathon.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@Table(name = "HotWheel")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Hotwheel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String model;
    private String collection;
    private Integer year;

    @EnumeratedValue
    private ConditionValue condition;

    private boolean is_deleted;
}
