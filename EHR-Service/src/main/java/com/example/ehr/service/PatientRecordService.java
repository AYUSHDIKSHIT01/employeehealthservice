package com.example.ehr.service;

import com.example.ehr.dto.PatientRecordDto;
import com.example.ehr.exception.ResourceNotFoundException;
import com.example.ehr.messaging.EventPublisher;
import com.example.ehr.messaging.PatientRecordUpdatedEvent;
import com.example.ehr.model.AuditLog;
import com.example.ehr.model.Patient;
import com.example.ehr.repository.AuditLogRepository;
import com.example.ehr.repository.PatientRepository;
import com.example.ehr.security.CurrentUser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.concurrent.CompletableFuture;

@Service
public class PatientRecordService {
    private static final Logger log = LoggerFactory.getLogger(PatientRecordService.class);

    private final PatientRepository patientRepository;
    private final AuditLogRepository auditLogRepository;
    private final EventPublisher eventPublisher;

    public PatientRecordService(PatientRepository patientRepository, AuditLogRepository auditLogRepository, EventPublisher eventPublisher) {
        this.patientRepository = patientRepository;
        this.auditLogRepository = auditLogRepository;
        this.eventPublisher = eventPublisher;
    }

    @Cacheable(value = "patientRecords", key = "#patientId")
    @Transactional(readOnly = true)
    @PreAuthorize("hasAnyRole('DOCTOR','NURSE','ADMIN')")
    public Patient getPatient(Long patientId) {
        log.info("Fetching patient {} from DB (or cache miss)", patientId);
        return patientRepository.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found: " + patientId));
    }

    @CacheEvict(value = "patientRecords", key = "#patientId")
    @Transactional
    @PreAuthorize("hasAnyRole('DOCTOR','ADMIN')")
    public Patient updatePatient(Long patientId, PatientRecordDto dto) {
        Patient existing = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found: " + patientId));
        existing.setName(dto.getName());
        existing.setDateOfBirth(dto.getDateOfBirth());
        existing.getTreatments().clear();
        existing.getTreatments().addAll(PatientRecordManager.toEntity(dto).getTreatments());
        existing.getTreatments().forEach(t -> t.setPatient(existing));
        Patient saved = patientRepository.save(existing);
        logAudit("UPDATE_PATIENT", "Updated patient " + saved.getId());

        publishPatientUpdatedEvent(saved.getId());
        return saved;
    }

    private void logAudit(String action, String details) {
        AuditLog logEntity = new AuditLog();
        logEntity.setUsername(CurrentUser.username());
        logEntity.setAction(action);
        logEntity.setDetails(details);
        auditLogRepository.save(logEntity);
    }

    @Async("eventExecutor")
    protected CompletableFuture<Void> publishPatientUpdatedEvent(Long patientId) {
        log.info("Publishing PatientRecordUpdatedEvent for patient {}", patientId);
        eventPublisher.publish(new PatientRecordUpdatedEvent(patientId));
        return CompletableFuture.completedFuture(null);
    }
}