package com.iliana.clinicpatientdemo.data;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String DB_URL = "jdbc:sqlite:clinic.db";


    //opens a connection to a SQLite file called clinic.db. If that file doesn't exist yet, SQLite will automatically create it the first time we connect
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }
}
