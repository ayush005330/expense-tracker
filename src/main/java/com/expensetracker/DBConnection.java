package com.expensetracker;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.File;

public class DBConnection {

    private static final String URL = "jdbc:sqlite:expense_tracker.db";

    public static Connection getConnection() {

        try {
            File dbFile = new File("expense_tracker.db");

            System.out.println("Database Location: "
                    + dbFile.getAbsolutePath());

            Connection connection = DriverManager.getConnection(URL);

            System.out.println("Database connected successfully!");

            return connection;

        } catch (SQLException e) {

            System.out.println("Database connection failed!");
            e.printStackTrace();

            return null;
        }
    }
}