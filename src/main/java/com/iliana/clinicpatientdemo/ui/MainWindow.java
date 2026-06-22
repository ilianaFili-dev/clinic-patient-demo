package com.iliana.clinicpatientdemo.ui;

import com.iliana.clinicpatientdemo.service.PatientService;

import javax.swing.*;
import java.awt.*;

public class MainWindow extends JFrame {

    private final PatientService patientService;

    public MainWindow(PatientService patientService) {
        this.patientService = patientService;
        initialiseUI();
    }

    private void initialiseUI() {

        // window setup
        setTitle("Clinic Patient Demo");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // tabbed pane - holds all our panels
        JTabbedPane tabbedPane = new JTabbedPane();

        // tab 1 - patient list
        PatientListPanel patientListPanel = new PatientListPanel(patientService);
        tabbedPane.addTab("Patient List", patientListPanel);

        // tab 2 - add patient
        AddPatientPanel addPatientPanel = new AddPatientPanel(patientService, patientListPanel);
        tabbedPane.addTab("Add Patient", addPatientPanel);

        // add tabbed pane to frame
        add(tabbedPane, BorderLayout.CENTER);
    }

    public void launch() {
        setVisible(true);
    }
}