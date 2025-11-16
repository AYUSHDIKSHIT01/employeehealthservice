package com.example.ehr.interoperability;

import com.example.ehr.model.Patient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class InteroperabilityHandler {
    private static final Logger log = LoggerFactory.getLogger(InteroperabilityHandler.class);
    private final FhirMapper fhirMapper;

    public InteroperabilityHandler(FhirMapper fhirMapper) {
        this.fhirMapper = fhirMapper;
    }

    public String toFhirBundle(Patient patient) {
        String json = fhirMapper.toPatientBundle(patient);
        log.debug("FHIR bundle generated for patient {}", patient.getId());
        return json;
    }
}