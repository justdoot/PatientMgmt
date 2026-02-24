package com.pm.patientservices.service;

import com.pm.patientservices.models.PatientCreateModel;
import com.pm.patientservices.models.PatientModel;

import java.util.List;

public interface PatientService {

    List<PatientModel> getPatients();

    PatientModel createPatient(PatientCreateModel patient);

    PatientModel updatePatient(PatientCreateModel patient);

    Boolean deletePatient(Long id);
}
