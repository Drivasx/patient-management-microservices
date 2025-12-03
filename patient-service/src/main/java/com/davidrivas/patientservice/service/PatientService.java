package com.davidrivas.patientservice.service;

import com.davidrivas.patientservice.dto.PatientRequestDTO;
import com.davidrivas.patientservice.dto.PatientResponseDTO;
import com.davidrivas.patientservice.exception.EmailAlreadyUsedException;
import com.davidrivas.patientservice.exception.PatientNotFoundException;
import com.davidrivas.patientservice.grpc.BillingServiceGrpcClient;
import com.davidrivas.patientservice.kafka.KafkaProducer;
import com.davidrivas.patientservice.mapper.PatientMapper;
import com.davidrivas.patientservice.model.Patient;
import com.davidrivas.patientservice.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;

    private final BillingServiceGrpcClient billingServiceGrpcClient;

    private final KafkaProducer kafkaProducer;


    public List<PatientResponseDTO> getAllPatients(){
        return patientRepository.findAll().stream().map(PatientMapper::toResponse).toList();
    }


    public PatientResponseDTO createPatient(PatientRequestDTO request){
        if(patientRepository.existsByEmail(request.getEmail())){
            throw new EmailAlreadyUsedException("Ya hay un paciente con el email " + request.getEmail());
        }

        Patient created = patientRepository.save(PatientMapper.toEntity(request));

        billingServiceGrpcClient.createBillingAccount(created.getId().toString(), created.getName(), created.getEmail());

        kafkaProducer.sendEvent(created);

        return PatientMapper.toResponse(created);
    }

    public PatientResponseDTO updatePatient(UUID id, PatientRequestDTO request){
        Patient patient = patientRepository.findById(id).orElseThrow(
                () -> new PatientNotFoundException("El paciente con id "+id+" no existe"));

        if(patientRepository.existsByEmailAndIdNot(request.getEmail(), id)){
            throw new EmailAlreadyUsedException("Ya hay un paciente con el email " + request.getEmail());
        }

        patient.setName(request.getName());
        patient.setEmail(request.getEmail());
        patient.setAddress(request.getAddress());
        patient.setDateOfBirth(LocalDate.parse(request.getDateOfBirth()));

        return PatientMapper.toResponse(patientRepository.save(patient));
    }

    public void deletePatient(UUID id){
        Patient patient = patientRepository.findById(id).orElseThrow(
                () -> new PatientNotFoundException("El paciente con id "+id+" no existe"));
        patientRepository.delete(patient);
    }
}
