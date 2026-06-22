package com.iliana.clinicpatientdemo;

import com.iliana.clinicpatientdemo.data.PatientDao;
import com.iliana.clinicpatientdemo.service.PatientService;
import com.iliana.clinicpatientdemo.ui.MainWindow;

import javax.swing.*;

public class Main {

    public static void main(String[] args) {

        // composition root - wire everything together here
        PatientDao dao = new PatientDao();
        dao.createTableIfNotExists();

        PatientService service = new PatientService(dao);

        // launch UI on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            MainWindow window = new MainWindow(service);
            window.launch();
        });
    }
}