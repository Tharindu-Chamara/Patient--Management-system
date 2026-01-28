package edu.example.patientservice.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PatientEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @NotBlank(message = "Patient name cannot be blank")
    @NotNull(message = "Patient name cannot be null")
    private String name;

    @NotNull
    @Email
    private String email;

    @NotNull
    private String address;
    @NotNull

    @NotNull
    private LocalDate  dateOfBirth;

    @NotNull
    private  LocalDate registeredDate;


}
