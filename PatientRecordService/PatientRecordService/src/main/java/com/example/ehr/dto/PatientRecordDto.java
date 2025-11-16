package com.example.ehr.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Setter
@Getter
public class PatientRecordDto {
    @NotBlank
    private String name;

    @NotNull
    private LocalDate dateOfBirth;

    private List<TreatmentDto> treatments;

}