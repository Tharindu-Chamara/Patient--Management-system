package edu.example.patientservice.controller;

import edu.example.patientservice.dto.Patient;
import edu.example.patientservice.service.PatientService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@Slf4j
@RequestMapping("/patient")
public class PatientController {

    private final PatientService patientService;

    @PostMapping("/add")
    public ResponseEntity<Patient> addPatient(@RequestBody Patient patient){
        Patient patient1 = patientService.addPatient(patient);
        return ResponseEntity.ok(patient1);
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<Patient>> getAllPatient(){
        List<Patient> allPatient = patientService.getAllPatient();
        return  ResponseEntity.ok(allPatient);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deletePatient(@PathVariable UUID id) {
        String s = patientService.deletePatient(id);
        return ResponseEntity.ok().body(s);

    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Patient> updatePatient(@PathVariable UUID id, @RequestBody Patient patient) {
        Patient patient1 = patientService.updatePatient(id, patient);
        return ResponseEntity.ok(patient1);
    }

    @PostMapping("Search/{id}")
    public ResponseEntity<Patient> searchPatient(@PathVariable UUID id) {
        Patient patient = patientService.searchPatient(id);
        return  ResponseEntity.ok(patient);
    }


}
