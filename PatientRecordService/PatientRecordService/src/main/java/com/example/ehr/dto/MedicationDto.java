package com.example.ehr.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class MedicationDto {
    @NotBlank
    private String name;
    @NotBlank
    private String dosage;

}