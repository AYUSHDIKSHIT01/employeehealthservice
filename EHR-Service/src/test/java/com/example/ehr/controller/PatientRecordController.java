package com.example.ehr.controller;

import com.example.ehr.dto.PatientRecordDto;
import com.example.ehr.model.Patient;
import com.example.ehr.service.PatientRecordService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/patients")
public class PatientRecordController {

    private final PatientRecordService service;

    public PatientRecordController(PatientRecordService service) {
        this.service = service;
    }

    // GET /api/v1/patients/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Patient> getPatient(@PathVariable Long id) {
        return ResponseEntity.ok(service.getPatient(id));
    }

    // PUT /api/v1/patients/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Patient> updatePatient(@PathVariable Long id,
                                                 @Valid @RequestBody PatientRecordDto dto) {
        return ResponseEntity.ok(service.updatePatient(id, dto));
    }
}
