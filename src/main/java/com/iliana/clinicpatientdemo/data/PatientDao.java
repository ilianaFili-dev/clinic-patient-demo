package com.iliana.clinicpatientdemo.data;

import com.iliana.clinicpatientdemo.exception.DuplicatePatientException;
import com.iliana.clinicpatientdemo.model.Patient;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PatientDao {

    // creates the patients table if it doesn't already exist
    // patient_id has UNIQUE constraint - database enforces no duplicates
    public void createTableIfNotExists() {
        String sql = """
                CREATE TABLE IF NOT EXISTS patients (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    patient_id TEXT NOT NULL UNIQUE,
                    first_name TEXT NOT NULL,
                    last_name TEXT NOT NULL,
                    last_scan_date TEXT
                );
                """;

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // adds a new patient record
    // throws DuplicatePatientException if patient_id already exists in database
    public void addPatient(Patient patient) throws DuplicatePatientException {
        String sql = "INSERT INTO patients (patient_id, first_name, last_name, last_scan_date) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, patient.getPatientId());
            stmt.setString(2, patient.getFirstName());
            stmt.setString(3, patient.getLastName());
            stmt.setString(4, patient.getLastScanDate());
            stmt.executeUpdate();

        } catch (SQLException e) {
            // SQLite error code 19 = SQLITE_CONSTRAINT (unique constraint violated)
            if (e.getErrorCode() == 19) {
                throw new DuplicatePatientException(
                        "Patient ID " + patient.getPatientId() + " already exists."
                );
            }
            e.printStackTrace();
        }
    }

    // retrieves all patient records
    public List<Patient> getAllPatients() {
        List<Patient> patients = new ArrayList<>();
        String sql = "SELECT * FROM patients";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Patient patient = new Patient(
                        rs.getInt("id"),
                        rs.getString("patient_id"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getString("last_scan_date")
                );
                patients.add(patient);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return patients;
    }
}