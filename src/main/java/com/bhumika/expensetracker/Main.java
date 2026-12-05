package com.bhumika.expensetracker;

import com.bhumika.expensetracker.dao.ExpenseDAO;
import com.bhumika.expensetracker.model.Expense;
import com.bhumika.expensetracker.service.ExpenseService;
import com.bhumika.expensetracker.util.ExpenseValidator;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final ExpenseService service = new ExpenseService(new ExpenseDAO());

    public static void main(String[] args) {
        System.out.println("===== Personal Expense Tracker =====");
        while (true) {
            System.out.println();
            System.out.println("1. Add expense");
            System.out.println("2. View all expenses");
            System.out.println("3. View expenses of a month");
            System.out.println("4. Update expense");
            System.out.println("5. Delete expense");
            System.out.println("6. Monthly category report");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");
            String choice = sc.nextLine().trim();

            try {
                switch (choice) {
                    case "1" -> addExpense();
                    case "2" -> printList(service.getAllExpenses());
                    case "3" -> viewByMonth();
                    case "4" -> updateExpense();
                    case "5" -> deleteExpense();
                    case "6" -> monthlyReport();
                    case "0" -> {
                        System.out.println("Goodbye!");
                        return;
                    }
                    default -> System.out.println("Invalid option. Enter a number from 0 to 6.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Input error: " + e.getMessage());
            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            }
        }
    }

    private static void addExpense() throws SQLException {
        String title = ask("Title: ");
        String category = ask("Category " + ExpenseValidator.CATEGORIES + ": ");
        String amount = ask("Amount: ");
        String date = ask("Date (yyyy-MM-dd, press Enter for today): ");
        int id = service.addExpense(title, category, amount, date);
        System.out.println("Expense saved with id " + id);
    }

    private static void viewByMonth() throws SQLException {
        int year = askInt("Year (e.g. 2026): ");
        int month = askInt("Month (1-12): ");
        printList(service.getExpensesByMonth(year, month));
    }

    private static void updateExpense() throws SQLException {
        int id = askInt("Id of the expense to update: ");
        String title = ask("New title: ");
        String category = ask("New category " + ExpenseValidator.CATEGORIES + ": ");
        String amount = ask("New amount: ");
        String date = ask("New date (yyyy-MM-dd, press Enter for today): ");
        boolean updated = service.updateExpense(id, title, category, amount, date);
        System.out.println(updated ? "Expense updated." : "No expense found with id " + id);
    }

    private static void deleteExpense() throws SQLException {
        int id = askInt("Id of the expense to delete: ");
        String confirm = ask("Are you sure? (y/n): ");
        if (!confirm.equalsIgnoreCase("y")) {
            System.out.println("Delete cancelled.");
            return;
        }
        boolean deleted = service.deleteExpense(id);
        System.out.println(deleted ? "Expense deleted." : "No expense found with id " + id);
    }

    private static void monthlyReport() throws SQLException {
        int year = askInt("Year (e.g. 2026): ");
        int month = askInt("Month (1-12): ");
        Map<String, BigDecimal> summary = service.getCategorySummary(year, month);
        if (summary.isEmpty()) {
            System.out.println("No expenses in that month.");
            return;
        }
        BigDecimal grandTotal = BigDecimal.ZERO;
        System.out.println(String.format("%-15s %12s", "CATEGORY", "TOTAL (Rs)"));
        for (Map.Entry<String, BigDecimal> entry : summary.entrySet()) {
            System.out.println(String.format("%-15s %12s", entry.getKey(), entry.getValue()));
            grandTotal = grandTotal.add(entry.getValue());
        }
        System.out.println(String.format("%-15s %12s", "GRAND TOTAL", grandTotal));
    }

    private static void printList(List<Expense> list) {
        if (list.isEmpty()) {
            System.out.println("No expenses found.");
            return;
        }
        System.out.println(String.format("%-4s %-14s %-25s %10s  %s", "ID", "CATEGORY", "TITLE", "AMOUNT", "DATE"));
        list.forEach(System.out::println);
        System.out.println("Total: Rs " + ExpenseService.calculateTotal(list));
    }

    private static String ask(String prompt) {
        System.out.print(prompt);
        return sc.nextLine();
    }

    private static int askInt(String prompt) {
        String input = ask(prompt).trim();
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("'" + input + "' is not a whole number.");
        }
    }
}