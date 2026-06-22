package com.iliana.clinicpatientdemo.service;

import com.iliana.clinicpatientdemo.data.PatientDao;
import com.iliana.clinicpatientdemo.exception.DuplicatePatientException;
import com.iliana.clinicpatientdemo.exception.ValidationException;
import com.iliana.clinicpatientdemo.model.Patient;

import java.util.List;

public class PatientService {

    private static final int PATIENT_ID_LENGTH =6;

    private final PatientDao patientDao;

    // constructor injection - PatientDao is passed in, not created inside
    public PatientService(PatientDao patientDao) {
        this.patientDao = patientDao;
    }


    public void validatePatient(Patient patient) throws ValidationException {

        // validate patient ID
        String patientId = patient.getPatientId();
        if (patientId == null || patientId.isBlank()) {
            throw new ValidationException("Patient ID cannot be empty.");
        }
        if (patientId.length() != PATIENT_ID_LENGTH) {
            throw new ValidationException("Patient ID must be exactly 6 characters.");
        }
        if (!patientId.matches("\\d+")) {
            throw new ValidationException("Patient ID must be numeric.");
        }

        // validate first name
        if (patient.getFirstName() == null || patient.getFirstName().isBlank()) {
            throw new ValidationException("First name cannot be blank.");
        }

        // validate last name
        if (patient.getLastName() == null || patient.getLastName().isBlank()) {
            throw new ValidationException("Last name cannot be blank.");
        }

        // validate last scan date - optional but if provided must match YYYY-MM-DD
        String date = patient.getLastScanDate();
        if (date != null && !date.isBlank()) {
            if (!date.matches("\\d{4}-\\d{2}-\\d{2}")) {
                throw new ValidationException("Last scan date must be in YYYY-MM-DD format.");
            }
        }
    }

    public void addPatient(Patient patient) throws ValidationException, DuplicatePatientException {
        validatePatient(patient);
        patientDao.addPatient(patient);
    }

    public List<Patient> getAllPatients() {
        return patientDao.getAllPatients();
    }
}