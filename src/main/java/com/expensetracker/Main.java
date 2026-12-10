package com.expensetracker;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ExpenseTable.createTable();

        ExpenseDAO dao = new ExpenseDAO();

        while (true) {

            System.out.println("\n===== EXPENSE TRACKER =====");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Update Expense");
            System.out.println("4. Delete Expense");
            System.out.println("5. Total Expenses");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    dao.addExpense();
                    break;

                case 2:
                    System.out.println("View Expenses - Coming Soon");
                    break;

                case 3:
                    System.out.println("Update Expense - Coming Soon");
                    break;

                case 4:
                    System.out.println("Delete Expense - Coming Soon");
                    break;

                case 5:
                    System.out.println("Total Expenses - Coming Soon");
                    break;

                case 6:
                    System.out.println("Thank you for using Expense Tracker!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}