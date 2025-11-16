package com.example.ehr.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LabResultDto {
    @NotBlank
    private String testName;
    @NotBlank
    private String resultValue;

}