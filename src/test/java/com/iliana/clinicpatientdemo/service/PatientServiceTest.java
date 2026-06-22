package com.iliana.clinicpatientdemo.service;

import com.iliana.clinicpatientdemo.data.PatientDao;
import com.iliana.clinicpatientdemo.exception.ValidationException;
import com.iliana.clinicpatientdemo.model.Patient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class PatientServiceTest {

    private PatientService service;

    @BeforeEach
    void setUp() {
        service = new PatientService(new PatientDao());
    }

    // ---- VALID PATIENT ----

    @Test
    void validPatientPass() {
        Patient patient = new Patient(0, "123456", "Anna", "Smith", "2026-06-22");
        assertDoesNotThrow(() -> service.validatePatient(patient));
    }

    // ---- PATIENT ID TESTS ----

    @Test
    void patientId_empty_throwsValidationException() {
        Patient patient = new Patient(0, "", "Anna", "Smith", "2026-06-22");
        assertThrows(ValidationException.class, () -> service.validatePatient(patient));
    }

    @Test
    void patientId_blank_throwsValidationException() {
        Patient patient = new Patient(0, "   ", "Anna", "Smith", "2026-06-22");
        assertThrows(ValidationException.class, () -> service.validatePatient(patient));
    }

    @Test
    void patientId_tooShort_throwsValidationException() {
        Patient patient = new Patient(0, "12345", "Anna", "Smith", "2026-06-22");
        assertThrows(ValidationException.class, () -> service.validatePatient(patient));
    }

    @Test
    void patientId_tooLong_throwsValidationException() {
        Patient patient = new Patient(0, "1234567", "Anna", "Smith", "2026-06-22");
        assertThrows(ValidationException.class, () -> service.validatePatient(patient));
    }

    @Test
    void patientId_nonNumeric_throwsValidationException() {
        Patient patient = new Patient(0, "12AB56", "Anna", "Smith", "2026-06-22");
        assertThrows(ValidationException.class, () -> service.validatePatient(patient));
    }

    // ---- FIRST NAME TESTS ----

    @Test
    void firstName_blank_throwsValidationException() {
        Patient patient = new Patient(0, "123456", "   ", "Smith", "2026-06-22");
        assertThrows(ValidationException.class, () -> service.validatePatient(patient));
    }

    // ---- LAST NAME TESTS ----

    @Test
    void lastName_blank_throwsValidationException() {
        Patient patient = new Patient(0, "123456", "Anna", "   ", "2026-06-22");
        assertThrows(ValidationException.class, () -> service.validatePatient(patient));
    }

    // ---- LAST SCAN DATE TESTS ----

    @Test
    void lastScanDate_empty_doesNotThrow() {
        Patient patient = new Patient(0, "123456", "Anna", "Smith", "");
        assertDoesNotThrow(() -> service.validatePatient(patient));
    }

    @Test
    void lastScanDate_wrongFormat_throwsValidationException() {
        Patient patient = new Patient(0, "123456", "Anna", "Smith", "22-06-2026");
        assertThrows(ValidationException.class, () -> service.validatePatient(patient));
    }

    @Test
    void lastScanDate_garbage_throwsValidationException() {
        Patient patient = new Patient(0, "123456", "Anna", "Smith", "not-a-date");
        assertThrows(ValidationException.class, () -> service.validatePatient(patient));
    }
}