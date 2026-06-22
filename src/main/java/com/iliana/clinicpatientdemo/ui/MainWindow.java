package com.iliana.clinicpatientdemo.ui;

import com.iliana.clinicpatientdemo.service.PatientService;
import com.iliana.clinicpatientdemo.util.LanguageManager;

import javax.swing.*;
import java.awt.*;

public class MainWindow extends JFrame {

    private final PatientService patientService;
    private JTabbedPane tabbedPane;
    private PatientListPanel patientListPanel;
    private AddPatientPanel addPatientPanel;
    private JButton languageButton;

    public MainWindow(PatientService patientService) {
        this.patientService = patientService;
        initialiseUI();
    }

    private void initialiseUI() {
        setTitle("Clinic Patient Demo");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // language toggle button at the top right
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        languageButton = new JButton(LanguageManager.get("language.toggle"));
        topPanel.add(languageButton);
        add(topPanel, BorderLayout.NORTH);

        // tabbed pane
        tabbedPane = new JTabbedPane();
        patientListPanel = new PatientListPanel(patientService);
        addPatientPanel = new AddPatientPanel(patientService, patientListPanel);

        tabbedPane.addTab(LanguageManager.get("tab.patientList"), patientListPanel);
        tabbedPane.addTab(LanguageManager.get("tab.addPatient"), addPatientPanel);
        add(tabbedPane, BorderLayout.CENTER);

        // language toggle button action
        languageButton.addActionListener(e -> {
            LanguageManager.toggleLanguage();
            refreshLanguage();
            patientListPanel.refreshLanguage();
            addPatientPanel.refreshLanguage();
        });
    }

    private void refreshLanguage() {
        tabbedPane.setTitleAt(0, LanguageManager.get("tab.patientList"));
        tabbedPane.setTitleAt(1, LanguageManager.get("tab.addPatient"));
        languageButton.setText(LanguageManager.get("language.toggle"));
    }

    public void launch() {
        setVisible(true);
    }
}