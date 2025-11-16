package com.example.ehr.interoperability;

import ca.uhn.fhir.context.FhirContext;
import org.hl7.fhir.r4.model.Bundle;
import org.hl7.fhir.r4.model.Patient;
import org.springframework.stereotype.Component;

@Component
public class FhirMapper {
    private final FhirContext ctx = FhirContext.forR4();

    public String toPatientBundle(com.example.ehr.model.Patient src) {
        Patient pat = new Patient();
        pat.addName().setFamily(src.getName());
        Bundle bundle = new Bundle();
        bundle.addEntry().setResource(pat);
        return ctx.newJsonParser().encodeResourceToString(bundle);
    }
}