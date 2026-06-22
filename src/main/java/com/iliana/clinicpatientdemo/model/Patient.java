package com.iliana.clinicpatientdemo.model;

public class Patient {


    private int id;
    private String patientId;
    private String firstName;
    private String lastName;
    private String lastScanDate;



    public Patient(int id, String patientId, String firstName, String lastName, String lastScanDate) {
        this.id = id;
        this.patientId = patientId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.lastScanDate = lastScanDate;

    }

    public int getId() {
        return id;
    }

    public String getPatientId() {
        return patientId;
    }



    public String getFirstName() {
        return firstName;
    }



    public String getLastName() {
        return lastName;
    }


    public String getLastScanDate() {
        return lastScanDate;
    }

    @Override
    public String toString() {
        return patientId + " - " + firstName + " - " + lastName + " - " + lastScanDate;
    }

}
