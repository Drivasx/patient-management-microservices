package com.davidrivas.patientservice.mapper;

import com.davidrivas.patientservice.dto.PatientRequestDTO;
import com.davidrivas.patientservice.dto.PatientResponseDTO;
import com.davidrivas.patientservice.model.Patient;

import java.time.LocalDate;

public class PatientMapper {

    public static PatientResponseDTO toResponse(Patient patient){
        PatientResponseDTO response = new PatientResponseDTO();
        response.setId(patient.getId());
        response.setName(patient.getName());
        response.setEmail(patient.getEmail());
        response.setAddress(patient.getAddress());
        response.setDateOfBirth(patient.getDateOfBirth().toString());

        return response;
    }

    public static Patient toEntity(PatientRequestDTO request){
        Patient patient = new Patient();
        patient.setName(request.getName());
        patient.setEmail(request.getEmail());
        patient.setAddress(request.getAddress());
        patient.setDateOfBirth(LocalDate.parse(request.getDateOfBirth()));
        patient.setRegisteredDate(LocalDate.parse(request.getRegisteredDate()));

        return patient;
    }
}
