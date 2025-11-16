package com.example.ehr.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "patient_records")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PatientRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String patientId;

    private String name;

    private LocalDate dateOfBirth;

    @ElementCollection
    private List<String> diagnoses;

    @ElementCollection
    private List<String> medications;

    @ElementCollection
    private List<String> labResults;

    private LocalDate lastUpdated;
}
