package com.pm.patientservices.controller;

import com.pm.patientservices.models.PatientCreateModel;
import com.pm.patientservices.models.PatientModel;
import com.pm.patientservices.models.validators.UpdatePatientGroup;
import com.pm.patientservices.service.PatientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.groups.Default;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/patients")
@Tag(name = "Patient", description = "API for managing Patients")
public class PatientController {

    @Autowired
    private PatientService patientService;

    @GetMapping
    @Operation(summary = "Get Patients")
    public ResponseEntity<List<PatientModel>> getPatients()
    {
        return ResponseEntity.ok().body(patientService.getPatients());
    }

    @PostMapping
    @Operation(summary = "Create Patient")
    public ResponseEntity<?> createPatient(@Valid @RequestBody PatientCreateModel patient)
    {
        return ResponseEntity.ok().body(patientService.createPatient(patient));
    }

    @PutMapping
    @Operation(summary = "Update Patient")
    public ResponseEntity<?> updatePatient(@Validated({Default.class, UpdatePatientGroup.class}) @RequestBody PatientCreateModel patient) {
        return ResponseEntity.ok().body(patientService.updatePatient(patient));
    }

    @DeleteMapping
    @Operation(summary = "Delete Patient")
    public ResponseEntity<?> deletePatient(@RequestParam Long id) {
        return ResponseEntity.ok().body(patientService.deletePatient(id));
    }
}
