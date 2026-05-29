package com.example.projecthackathon.model.dto;


import com.example.projecthackathon.model.entity.ConditionValue;
import jakarta.persistence.EnumeratedValue;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ResponseHotWheelDTO {
    private Long id;
    private String model;
    private String collection;
    private Integer year;

    @EnumeratedValue
    private ConditionValue condition;

    private boolean is_deleted;

}
