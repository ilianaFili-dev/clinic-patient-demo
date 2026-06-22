package com.iliana.clinicpatientdemo.ui;

import com.iliana.clinicpatientdemo.exception.DuplicatePatientException;
import com.iliana.clinicpatientdemo.exception.ValidationException;
import com.iliana.clinicpatientdemo.model.Patient;
import com.iliana.clinicpatientdemo.service.PatientService;
import com.iliana.clinicpatientdemo.util.LanguageManager;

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

    // labels we need to update on language change
    private JLabel patientIdLabel;
    private JLabel firstNameLabel;
    private JLabel lastNameLabel;
    private JLabel lastScanDateLabel;
    private JButton saveButton;

    public AddPatientPanel(PatientService patientService, PatientListPanel patientListPanel) {
        this.patientService = patientService;
        this.patientListPanel = patientListPanel;
        initialiseUI();
    }

    private void initialiseUI() {
        setLayout(new BorderLayout());

        // --- FORM PANEL ---
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;

        // Patient ID row
        gbc.gridx = 0; gbc.gridy = 0;
        patientIdLabel = new JLabel(LanguageManager.get("field.patientId"));
        formPanel.add(patientIdLabel, gbc);
        gbc.gridx = 1;
        patientIdField = new JTextField(20);
        formPanel.add(patientIdField, gbc);

        // First Name row
        gbc.gridx = 0; gbc.gridy = 1;
        firstNameLabel = new JLabel(LanguageManager.get("field.firstName"));
        formPanel.add(firstNameLabel, gbc);
        gbc.gridx = 1;
        firstNameField = new JTextField(20);
        formPanel.add(firstNameField, gbc);

        // Last Name row
        gbc.gridx = 0; gbc.gridy = 2;
        lastNameLabel = new JLabel(LanguageManager.get("field.lastName"));
        formPanel.add(lastNameLabel, gbc);
        gbc.gridx = 1;
        lastNameField = new JTextField(20);
        formPanel.add(lastNameField, gbc);

        // Last Scan Date row
        gbc.gridx = 0; gbc.gridy = 3;
        lastScanDateLabel = new JLabel(LanguageManager.get("field.lastScanDate"));
        formPanel.add(lastScanDateLabel, gbc);
        gbc.gridx = 1;
        lastScanDateField = new JTextField(20);
        formPanel.add(lastScanDateField, gbc);

        add(formPanel, BorderLayout.CENTER);

        // --- BOTTOM PANEL ---
        JPanel bottomPanel = new JPanel(new BorderLayout());

        feedbackLabel = new JLabel(" ");
        feedbackLabel.setHorizontalAlignment(SwingConstants.CENTER);
        feedbackLabel.setFont(feedbackLabel.getFont().deriveFont(Font.BOLD));
        bottomPanel.add(feedbackLabel, BorderLayout.CENTER);

        saveButton = new JButton(LanguageManager.get("button.save"));
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.add(saveButton);
        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(bottomPanel, BorderLayout.SOUTH);

        saveButton.addActionListener(e -> savePatient());
    }

    private void savePatient() {
        String patientId = patientIdField.getText().trim();
        String firstName = firstNameField.getText().trim();
        String lastName = lastNameField.getText().trim();
        String lastScanDate = lastScanDateField.getText().trim();

        Patient patient = new Patient(0, patientId, firstName, lastName, lastScanDate);

        try {
            patientService.addPatient(patient);

            feedbackLabel.setForeground(new Color(0, 128, 0));
            feedbackLabel.setText("✓ " + patientId + " saved successfully!");

            clearForm();
            patientListPanel.loadPatients();

        } catch (ValidationException e) {
            feedbackLabel.setForeground(Color.RED);
            feedbackLabel.setText(e.getMessage());

        } catch (DuplicatePatientException e) {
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

    // called by MainWindow when language is toggled
    public void refreshLanguage() {
        patientIdLabel.setText(LanguageManager.get("field.patientId"));
        firstNameLabel.setText(LanguageManager.get("field.firstName"));
        lastNameLabel.setText(LanguageManager.get("field.lastName"));
        lastScanDateLabel.setText(LanguageManager.get("field.lastScanDate"));
        saveButton.setText(LanguageManager.get("button.save"));
        feedbackLabel.setText(" "); // clear feedback on language change
    }
}