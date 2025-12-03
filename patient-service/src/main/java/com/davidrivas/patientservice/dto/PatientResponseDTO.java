package com.davidrivas.patientservice.dto;

import lombok.Data;

import java.util.UUID;

@Data
public class PatientResponseDTO {

    private UUID id;

    private String name;

    private String email;

    private String address;

    private String dateOfBirth;
}
