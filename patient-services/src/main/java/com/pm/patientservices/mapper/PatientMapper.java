package com.pm.patientservices.mapper;

import com.pm.patientservices.domain.Patient;
import com.pm.patientservices.models.PatientCreateModel;
import com.pm.patientservices.models.PatientModel;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class PatientMapper {

    static DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static PatientModel mapPatientModel(Patient patient)
    {
        PatientModel model = new PatientModel();
        model.setId(patient.getId().toString());
        model.setName(patient.getName());
        model.setEmail(patient.getEmail());
        model.setDob(patient.getDob().format(dtf));
        return model;
    }

    public static Patient mapPatient(PatientCreateModel patient, Patient newPatient)
    {
        newPatient.setName(patient.getName());
        newPatient.setDob(LocalDate.parse(patient.getDob(),dtf));
        newPatient.setEmail(patient.getEmail());
        return newPatient;
    }


}
