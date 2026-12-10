package com.expensetracker;

import java.sql.Connection;
import java.sql.Statement;

public class ExpenseTable {

    public static void createTable() {

        String sql = "CREATE TABLE IF NOT EXISTS expenses ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "title TEXT NOT NULL, "
                + "amount REAL NOT NULL, "
                + "category TEXT NOT NULL, "
                + "expense_date TEXT NOT NULL"
                + ")";

        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement()) {

            stmt.execute(sql);
            System.out.println("Expenses table created successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}