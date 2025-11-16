package com.example.ehr.service;

import com.example.ehr.dto.PatientRecordDto;
import com.example.ehr.messaging.EventPublisher;
import com.example.ehr.model.Patient;
import com.example.ehr.repository.AuditLogRepository;
import com.example.ehr.repository.PatientRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PatientRecordServiceTest {

    private PatientRepository patientRepository;
    private AuditLogRepository auditLogRepository;
    private EventPublisher eventPublisher;
    private PatientRecordService service;

    @BeforeEach
    void setUp() {
        patientRepository = mock(PatientRepository.class);
        auditLogRepository = mock(AuditLogRepository.class);
        eventPublisher = mock(EventPublisher.class);
        service = new PatientRecordService(patientRepository, auditLogRepository, eventPublisher);
    }

    @Test
    void getPatient_existing_returnsPatient() {
        Patient patient = new Patient();
        patient.setId(1L);
        patient.setName("Alice");

        when(patientRepository.findById(1L)).thenReturn(Optional.of(patient));

        Patient result = service.getPatient(1L);

        assertEquals("Alice", result.getName());
        verify(patientRepository, times(1)).findById(1L);
    }

    @Test
    void getPatient_notFound_throwsException() {
        when(patientRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> service.getPatient(99L));
    }

    @Test
    void updatePatient_success_publishesEventAndLogs() {
        Patient existing = new Patient();
        existing.setId(1L);

        when(patientRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(patientRepository.save(any(Patient.class))).thenAnswer(a -> a.getArgument(0));

        PatientRecordDto dto = new PatientRecordDto();
        dto.setName("John Doe");
        dto.setDateOfBirth(LocalDate.of(1990, 1, 1));

        Patient updated = service.updatePatient(1L, dto);

        assertEquals("John Doe", updated.getName());
        verify(eventPublisher, times(1)).publish(any());
        verify(auditLogRepository, times(1)).save(any());
    }

    @Test
    void updatePatient_notFound_throwsException() {
        when(patientRepository.findById(99L)).thenReturn(Optional.empty());

        PatientRecordDto dto = new PatientRecordDto();
        dto.setName("Ghost");

        assertThrows(RuntimeException.class, () -> service.updatePatient(99L, dto));
    }
}
