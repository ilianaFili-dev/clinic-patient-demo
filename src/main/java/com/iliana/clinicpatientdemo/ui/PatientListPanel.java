package com.iliana.clinicpatientdemo.ui;

import com.iliana.clinicpatientdemo.model.Patient;
import com.iliana.clinicpatientdemo.service.PatientService;
import com.iliana.clinicpatientdemo.util.LanguageManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class PatientListPanel extends JPanel {

    private final PatientService patientService;
    private final DefaultTableModel tableModel;
    private final JTable patientTable;

    // keep references to components we need to update on language change
    private JLabel searchLabel;
    private JTextField searchField;
    private JButton searchButton;
    private JButton showAllButton;
    private JButton refreshButton;

    public PatientListPanel(PatientService patientService) {
        this.patientService = patientService;

        setLayout(new BorderLayout());

        // --- SEARCH BAR ---
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchLabel = new JLabel(LanguageManager.get("search.label"));
        searchField = new JTextField(15);
        searchButton = new JButton(LanguageManager.get("search.button"));
        showAllButton = new JButton(LanguageManager.get("search.showAll"));

        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(showAllButton);
        add(searchPanel, BorderLayout.NORTH);

        // --- TABLE ---
        String[] columns = {"ID", "Patient ID", "First Name", "Last Name", "Last Scan Date"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        patientTable = new JTable(tableModel);
        patientTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        patientTable.getTableHeader().setReorderingAllowed(false);

        JScrollPane scrollPane = new JScrollPane(patientTable);
        add(scrollPane, BorderLayout.CENTER);

        // --- BUTTON PANEL ---
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        refreshButton = new JButton(LanguageManager.get("button.refresh"));
        buttonPanel.add(refreshButton);
        add(buttonPanel, BorderLayout.SOUTH);

        // --- WIRE UP BUTTONS ---
        refreshButton.addActionListener(e -> loadPatients());
        showAllButton.addActionListener(e -> loadPatients());
        searchButton.addActionListener(e -> {
            String searchTerm = searchField.getText().trim();
            if (searchTerm.isBlank()) {
                loadPatients();
                return;
            }
            filterPatients(searchTerm);
        });

        loadPatients();
    }

    public void loadPatients() {
        tableModel.setRowCount(0);
        List<Patient> patients = patientService.getAllPatients();
        for (Patient p : patients) {
            tableModel.addRow(new Object[]{
                    p.getId(),
                    p.getPatientId(),
                    p.getFirstName(),
                    p.getLastName(),
                    p.getLastScanDate()
            });
        }
    }

    private void filterPatients(String searchTerm) {
        tableModel.setRowCount(0);
        List<Patient> patients = patientService.getAllPatients();
        for (Patient p : patients) {
            if (p.getPatientId().contains(searchTerm)) {
                tableModel.addRow(new Object[]{
                        p.getId(),
                        p.getPatientId(),
                        p.getFirstName(),
                        p.getLastName(),
                        p.getLastScanDate()
                });
            }
        }
    }

    // called by MainWindow when language is toggled
    public void refreshLanguage() {
        searchLabel.setText(LanguageManager.get("search.label"));
        searchButton.setText(LanguageManager.get("search.button"));
        showAllButton.setText(LanguageManager.get("search.showAll"));
        refreshButton.setText(LanguageManager.get("button.refresh"));
    }
}