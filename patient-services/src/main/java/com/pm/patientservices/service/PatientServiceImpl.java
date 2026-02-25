package com.pm.patientservices.service;

import com.pm.patientservices.domain.Patient;
import com.pm.patientservices.exception.DuplicatePatientException;
import com.pm.patientservices.exception.PatientNotFoundException;
import com.pm.patientservices.grpc.BillingServiceGrpcClient;
import com.pm.patientservices.kafka.KafkaProducer;
import com.pm.patientservices.mapper.PatientMapper;
import com.pm.patientservices.models.PatientCreateModel;
import com.pm.patientservices.models.PatientModel;
import com.pm.patientservices.repository.PatientRepository;
import io.micrometer.common.util.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PatientServiceImpl implements PatientService {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private BillingServiceGrpcClient billingServiceGrpcClient;

    @Autowired
    private KafkaProducer kafkaProducer;

    @Override
    public List<PatientModel> getPatients() {
        List<Patient> patients = patientRepository.findAll();
        return patients.stream().map(PatientMapper::mapPatientModel).toList();
    }

    @Override
    public PatientModel createPatient(PatientCreateModel patient) {
        Patient newPatient = new Patient();
        patientRepository.findByEmail(patient.getEmail())
                .ifPresent(p -> {
                    throw new DuplicatePatientException();
                });
        newPatient = patientRepository.save(PatientMapper.mapPatient(patient,newPatient));

        billingServiceGrpcClient.createBillingAccount(newPatient.getId().toString(),newPatient.getName(),newPatient.getEmail());

        kafkaProducer.sendEvent(newPatient);

        return PatientMapper.mapPatientModel(newPatient);
    }

    @Override
    public PatientModel updatePatient(PatientCreateModel patient){
        Patient existingPatient = patientRepository.findById(patient.getId()).orElseThrow(PatientNotFoundException::new);
        if (StringUtils.isNotBlank(patient.getEmail())
                && !patient.getEmail().equalsIgnoreCase(existingPatient.getEmail())) {

            patientRepository.findByEmail(patient.getEmail())
                    .ifPresent(p -> {
                        throw new DuplicatePatientException();
                    });
        }
        return PatientMapper.mapPatientModel(patientRepository.save(PatientMapper.mapPatient(patient,existingPatient)));
    }

    @Override
    public Boolean deletePatient(Long id) {
        Patient existingPatient = patientRepository.findById(id).orElseThrow(PatientNotFoundException::new);
        patientRepository.delete(existingPatient);
        return true;

    }


}
