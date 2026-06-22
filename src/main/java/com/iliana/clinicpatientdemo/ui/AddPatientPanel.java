package com.iliana.clinicpatientdemo.ui;

import com.iliana.clinicpatientdemo.exception.DuplicatePatientException;
import com.iliana.clinicpatientdemo.exception.ValidationException;
import com.iliana.clinicpatientdemo.model.Patient;
import com.iliana.clinicpatientdemo.service.PatientService;

import javax.swing.*;
import java.awt.*;

public class AddPatientPanel extends JPanel {

    private final PatientService patientService;
    private final PatientListPanel patientListPanel;

    private JTextField patientIdField;
    private JTextField firstNameField;
    private JTextField lastNameField;
    private JTextField lastScanDateField;
    private JLabel feedbackLabel;

    public AddPatientPanel(PatientService patientService, PatientListPanel patientListPanel) {
        this.patientService = patientService;
        this.patientListPanel = patientListPanel;
        initialiseUI();
    }

    private void initialiseUI() {
        setLayout(new BorderLayout());

        // --- FORM PANEL in the centre ---
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;

        // Patient ID row
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Patient ID (6 digits):"), gbc);
        gbc.gridx = 1;
        patientIdField = new JTextField(20);
        formPanel.add(patientIdField, gbc);

        // First Name row
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("First Name:"), gbc);
        gbc.gridx = 1;
        firstNameField = new JTextField(20);
        formPanel.add(firstNameField, gbc);

        // Last Name row
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Last Name:"), gbc);
        gbc.gridx = 1;
        lastNameField = new JTextField(20);
        formPanel.add(lastNameField, gbc);

        // Last Scan Date row
        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("Last Scan Date (YYYY-MM-DD, optional):"), gbc);
        gbc.gridx = 1;
        lastScanDateField = new JTextField(20);
        formPanel.add(lastScanDateField, gbc);

        add(formPanel, BorderLayout.CENTER);

        // --- BOTTOM PANEL - button + feedback ---
        JPanel bottomPanel = new JPanel(new BorderLayout());

        // feedback label - shows success or error messages
        feedbackLabel = new JLabel(" ");
        feedbackLabel.setHorizontalAlignment(SwingConstants.CENTER);
        feedbackLabel.setFont(feedbackLabel.getFont().deriveFont(Font.BOLD));
        bottomPanel.add(feedbackLabel, BorderLayout.CENTER);

        // save button
        JButton saveButton = new JButton("Save Patient");
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.add(saveButton);
        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(bottomPanel, BorderLayout.SOUTH);

        // --- WIRE UP SAVE BUTTON ---
        saveButton.addActionListener(e -> savePatient());
    }

    private void savePatient() {
        // read values from fields
        String patientId = patientIdField.getText().trim();
        String firstName = firstNameField.getText().trim();
        String lastName = lastNameField.getText().trim();
        String lastScanDate = lastScanDateField.getText().trim();

        Patient patient = new Patient(0, patientId, firstName, lastName, lastScanDate);

        try {
            // validate first - service throws if anything is wrong
            patientService.validatePatient(patient);

            // persist to database
            patientService.addPatient(patient);

            // show success feedback
            feedbackLabel.setForeground(new Color(0, 128, 0));
            feedbackLabel.setText("Patient " + patientId + " saved successfully!");

            // clear the form
            clearForm();

            // refresh the patient list tab automatically
            patientListPanel.loadPatients();

        } catch (ValidationException e) {
            // show validation error in red
            feedbackLabel.setForeground(Color.RED);
            feedbackLabel.setText(e.getMessage());

        } catch (DuplicatePatientException e) {
            // show duplicate error in red
            feedbackLabel.setForeground(Color.RED);
            feedbackLabel.setText("Patient ID " + patientId + " already exists.");
        }
    }

    private void clearForm() {
        patientIdField.setText("");
        firstNameField.setText("");
        lastNameField.setText("");
        lastScanDateField.setText("");
    }
}