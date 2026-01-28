package edu.example.patientservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Patient {

    private String id;

    @NotBlank
    @Size(max=100,message = "Name can not be more than 100 characters")
    private String name;

    @NotBlank
    @Email(message = "email should be valid")
    private String email;

    @NotBlank(message = "Address cannot be blank")
    private String address;

    @NotBlank(message = "DataOfBirth cannot be blank")
    private String dateOfBirth;

    @NotBlank(message = "RegisteredDate cannot be blank")
    private String registeredDate;


}
