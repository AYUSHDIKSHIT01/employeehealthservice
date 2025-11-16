package com.example.ehr.service;

import com.example.ehr.dto.*;
import com.example.ehr.model.*;

import java.util.stream.Collectors;

public final class PatientRecordManager { // GOF: Facade for CRUD mapping
    private PatientRecordManager() {}

    public static Patient toEntity(PatientRecordDto dto) {
        Patient p = new Patient();
        p.setName(dto.getName());
        p.setDateOfBirth(dto.getDateOfBirth());
        if (dto.getTreatments() != null) {
            for (TreatmentDto tDto : dto.getTreatments()) {
                Treatment t = new Treatment();
                t.setPatient(p);
                t.setDiagnosis(tDto.getDiagnosis());
                t.setStartDate(tDto.getStartDate());
                t.setEndDate(tDto.getEndDate());
                if (tDto.getMedications() != null) {
                    t.setMedications(tDto.getMedications().stream().map(mDto -> {
                        Medication m = new Medication();
                        m.setTreatment(t);
                        m.setName(mDto.getName());
                        m.setDosage(mDto.getDosage());
                        return m;
                    }).collect(Collectors.toList()));
                }
                if (tDto.getLabResults() != null) {
                    t.setLabResults(tDto.getLabResults().stream().map(lDto -> {
                        LabResult l = new LabResult();
                        l.setTreatment(t);
                        l.setTestName(lDto.getTestName());
                        l.setResultValue(lDto.getResultValue());
                        return l;
                    }).collect(Collectors.toList()));
                }
                p.getTreatments().add(t);
            }
        }
        return p;
    }
}