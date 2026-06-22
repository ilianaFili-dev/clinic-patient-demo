package com.iliana.clinicpatientdemo.ui;

import com.iliana.clinicpatientdemo.model.Patient;
import com.iliana.clinicpatientdemo.service.PatientService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class PatientListPanel extends JPanel {

    private final PatientService patientService;
    private final DefaultTableModel tableModel;
    private final JTable patientTable;

    public PatientListPanel(PatientService patientService) {
        this.patientService = patientService;

        setLayout(new BorderLayout());

        // --- SEARCH BAR at the top ---
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel searchLabel = new JLabel("Search by Patient ID:");
        JTextField searchField = new JTextField(15);
        JButton searchButton = new JButton("Search");
        JButton showAllButton = new JButton("Show All");

        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(showAllButton);
        add(searchPanel, BorderLayout.NORTH);

        // --- TABLE in the centre ---
        String[] columns = {"ID", "Patient ID", "First Name", "Last Name", "Last Scan Date"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // make table read-only
            }
        };

        patientTable = new JTable(tableModel);
        patientTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        patientTable.getTableHeader().setReorderingAllowed(false);

        JScrollPane scrollPane = new JScrollPane(patientTable);
        add(scrollPane, BorderLayout.CENTER);

        // --- BUTTON PANEL at the bottom ---
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton refreshButton = new JButton("Refresh");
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

        // load patients when panel is first created
        loadPatients();
    }

    // loads all patients from db into the table
    public void loadPatients() {
        tableModel.setRowCount(0); // clear existing rows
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

    // filters patients by patient ID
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
}