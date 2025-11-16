package com.example.ehr.controller;

import com.example.ehr.dto.PatientRecordDto;
import com.example.ehr.model.Patient;
import com.example.ehr.service.PatientRecordService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PatientRecordController.class)
class PatientRecordControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PatientRecordService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getPatient_returns200AndPatient() throws Exception {
        Patient patient = new Patient();
        patient.setId(1L);
        patient.setName("Alice");

        when(service.getPatient(1L)).thenReturn(patient);

        mockMvc.perform(get("/api/v1/patients/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Alice"));
    }

    @Test
    void getPatient_notFound_returns404() throws Exception {
        when(service.getPatient(99L)).thenThrow(new RuntimeException("Patient not found"));

        mockMvc.perform(get("/api/v1/patients/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void updatePatient_returns200AndUpdatedPatient() throws Exception {
        PatientRecordDto dto = new PatientRecordDto();
        dto.setName("Bob");
        dto.setDateOfBirth(LocalDate.of(1995, 5, 5));

        Patient updated = new Patient();
        updated.setId(1L);
        updated.setName("Bob");

        when(service.updatePatient(1L, dto)).thenReturn(updated);

        mockMvc.perform(put("/api/v1/patients/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Bob"));
    }
}
