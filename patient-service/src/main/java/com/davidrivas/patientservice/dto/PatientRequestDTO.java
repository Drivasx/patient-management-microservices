package com.davidrivas.patientservice.dto;

import com.davidrivas.patientservice.dto.validators.CreatePatientValidationGroup;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PatientRequestDTO {

    @NotBlank(message = "El nombre no puede estar vacío")
    private String name;

    @NotBlank(message = "El email no puede estar vacio")
    @Email(message = "El email debe ser valido. E.j: test@example.com")
    private String email;

    @NotBlank(message = "La dirección no puede estar vacia")
    private String address;

    @NotBlank(message = "La fecha de nacimiento no puede estar vacia")
    private String dateOfBirth;

    @NotBlank(groups = CreatePatientValidationGroup.class, message = "La fecha de registro del usuario no debe estar vacia")
    private String registeredDate;
}
