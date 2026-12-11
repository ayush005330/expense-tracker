package com.expensetracker;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class ExpenseDAO {

    // 1. ADD EXPENSE
    public void addExpense(Scanner sc) {

        System.out.print("Enter expense title: ");
        String title = sc.nextLine();

        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        System.out.print("Enter category: ");
        String category = sc.nextLine();

        System.out.print("Enter date (YYYY-MM-DD): ");
        String date = sc.nextLine();

        String sql = "INSERT INTO expenses "
                + "(title, amount, category, expense_date) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, title);
            ps.setDouble(2, amount);
            ps.setString(3, category);
            ps.setString(4, date);

            ps.executeUpdate();

            System.out.println("Expense added successfully!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 2. VIEW EXPENSES
    public void viewExpenses() {

        String sql = "SELECT * FROM expenses";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n========== ALL EXPENSES ==========");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("--------------------------------");
                System.out.println("ID       : " + rs.getInt("id"));
                System.out.println("Title    : " + rs.getString("title"));
                System.out.println("Amount   : Rs. " + rs.getDouble("amount"));
                System.out.println("Category : " + rs.getString("category"));
                System.out.println("Date     : " + rs.getString("expense_date"));
            }

            if (!found) {
                System.out.println("No expenses found!");
            }

            System.out.println("--------------------------------");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 3. UPDATE EXPENSE
    public void updateExpense(Scanner sc) {

        System.out.print("Enter Expense ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter new title: ");
        String title = sc.nextLine();

        System.out.print("Enter new amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        System.out.print("Enter new category: ");
        String category = sc.nextLine();

        System.out.print("Enter new date (YYYY-MM-DD): ");
        String date = sc.nextLine();

        String sql = "UPDATE expenses SET title=?, amount=?, "
                + "category=?, expense_date=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, title);
            ps.setDouble(2, amount);
            ps.setString(3, category);
            ps.setString(4, date);
            ps.setInt(5, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Expense updated successfully!");
            } else {
                System.out.println("Expense ID not found!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 4. DELETE EXPENSE
    public void deleteExpense(Scanner sc) {

        System.out.print("Enter Expense ID to delete: ");
        int id = sc.nextInt();
        sc.nextLine();

        String sql = "DELETE FROM expenses WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Expense deleted successfully!");
            } else {
                System.out.println("Expense ID not found!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 5. TOTAL EXPENSES
    public void totalExpenses() {

        String sql = "SELECT SUM(amount) AS total FROM expenses";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {

                double total = rs.getDouble("total");

                System.out.println("\nTotal Expenses: Rs. " + total);
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}