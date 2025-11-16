package com.example.ehr.messaging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class EventPublisher {
    private static final Logger log = LoggerFactory.getLogger(EventPublisher.class);

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final String topic;

    public EventPublisher(KafkaTemplate<String, Object> kafkaTemplate,
                          @Value("${app.kafka.topic.patient-updated}") String topic) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    public void publish(PatientRecordUpdatedEvent event) {
        log.info("Publishing to topic {}: patientId={} ", topic, event.getPatientId());
        kafkaTemplate.send(topic, String.valueOf(event.getPatientId()), event);
    }
}