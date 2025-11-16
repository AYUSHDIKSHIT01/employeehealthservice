package com.example.ehr.messaging;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class PatientRecordUpdatedEvent {
    private Long patientId;

    public PatientRecordUpdatedEvent() {}

    public PatientRecordUpdatedEvent(Long patientId) {
        this.patientId = patientId;
    }

}