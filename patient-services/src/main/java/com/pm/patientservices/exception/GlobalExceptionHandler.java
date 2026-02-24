package com.pm.patientservices.exception;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
   public ResponseEntity<Map<String,String>> handleValidationException(MethodArgumentNotValidException ex)
    {
        Map<String,String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));

        return ResponseEntity.badRequest().body(errors);
    }


    @ExceptionHandler(PatientNotFoundException.class)
    public ResponseEntity<?> handlePatientException(PatientNotFoundException ex)
    {
        return ResponseEntity.badRequest().body("Patient not found");
    }

    @ExceptionHandler(DuplicatePatientException.class)
    public ResponseEntity<?> handlePatientException(DuplicatePatientException ex)
    {
        return ResponseEntity.badRequest().body("Duplicate Email");
    }

}
