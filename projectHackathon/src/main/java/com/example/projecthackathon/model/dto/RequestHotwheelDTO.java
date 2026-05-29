package com.example.projecthackathon.model.dto;


import com.example.projecthackathon.model.entity.ConditionValue;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumeratedValue;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RequestHotwheelDTO {
    @NotBlank(message = "Model khong duoc de trong")
    private String model;
    @NotBlank(message = "Collection khong duoc de trong")
    private String collection;
    @Min(value = 0, message = "So nam phai lon hon 0")
    private Integer year;

    @EnumeratedValue
    private ConditionValue condition;

    private boolean is_deleted;
}
