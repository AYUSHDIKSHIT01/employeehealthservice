package com.example.ehr.messaging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Component
public class Subscribers {
    private static final Logger log = LoggerFactory.getLogger(Subscribers.class);

    // Example subscribers for Billing and Insurance microservices
    @KafkaListener(topics = "${app.kafka.topic.patient-updated}", groupId = "billing-service")
    public void billingSubscriber(@Payload PatientRecordUpdatedEvent event) {
        log.info("[Billing] Received PatientRecordUpdatedEvent for patient {}", event.getPatientId());
    }

    @KafkaListener(topics = "${app.kafka.topic.patient-updated}", groupId = "insurance-service")
    public void insuranceSubscriber(@Payload PatientRecordUpdatedEvent event) {
        log.info("[Insurance] Received PatientRecordUpdatedEvent for patient {}", event.getPatientId());
    }
}