package com.example.ehr.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Setter
@Getter
public class TreatmentDto {
    @NotBlank
    private String diagnosis;
    private LocalDate startDate;
    private LocalDate endDate;
    private List<MedicationDto> medications;
    private List<LabResultDto> labResults;

}