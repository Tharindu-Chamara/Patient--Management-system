package edu.example.patientservice.service;

import edu.example.patientservice.dto.Patient;

import java.util.List;
import java.util.UUID;

public interface PatientService {
    Patient addPatient(Patient patient);

    List<Patient> getAllPatient();

    String deletePatient(UUID id);

    Patient  updatePatient(UUID id, Patient patient);

    Patient searchPatient(UUID id);
}
