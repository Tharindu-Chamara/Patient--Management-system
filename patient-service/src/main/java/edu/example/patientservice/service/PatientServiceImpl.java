package edu.example.patientservice.service;

import edu.example.patientservice.dto.Patient;
import edu.example.patientservice.entity.PatientEntity;
import edu.example.patientservice.exception.PatientNotFoundException;
import edu.example.patientservice.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService{

    private final PatientRepository patientRepository;
    private  final ObjectMapper mapper;


    @Override
    public Patient addPatient(Patient patient) {
        PatientEntity saved = patientRepository.save(mapper.convertValue(patient, PatientEntity.class));
        return mapper.convertValue(saved, Patient.class);
    }

    @Override
    public List<Patient> getAllPatient() {
        List<Patient> patients = new ArrayList<>();
        List<PatientEntity> all = patientRepository.findAll();
        for (PatientEntity patientEntity : all) {
            patients.add(mapper.convertValue(patientEntity, Patient.class));
        }
        return patients;
    }

    @Override
    public String deletePatient(UUID id) {
        patientRepository.deleteById(id);
        return "Successfully deleted";

    }

    @Override
    public Patient updatePatient(UUID id, Patient patient) {
        PatientEntity patientEntity = patientRepository.findById(id)
                .orElseThrow(() ->
                new PatientNotFoundException("Patient not found with id: " + id));
        patientEntity.setName(patient.getName());
        patientEntity.setDateOfBirth(LocalDate.parse(patient.getDateOfBirth()));
        patientEntity.setEmail(patient.getEmail());
        patientEntity.setRegisteredDate(LocalDate.parse(patient.getRegisteredDate()));
        patientEntity.setAddress(patient.getAddress());
        PatientEntity saved = patientRepository.save(patientEntity);
        return mapper.convertValue(saved, Patient.class);
     }

    @Override
    public Patient searchPatient(UUID id) {
        return patientRepository.findById(id)
                .map(patientEntity -> mapper.convertValue(patientEntity, Patient.class))
                .orElseThrow(() -> new PatientNotFoundException("Patient not found with id: " + id));
    }
}
