package com.bhumika.expensetracker.util;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class ExpenseValidator {

    public static final List<String> CATEGORIES =
            List.of("FOOD", "TRAVEL", "BILLS", "SHOPPING", "EDUCATION", "HEALTH", "ENTERTAINMENT", "OTHER");

    private ExpenseValidator() { }

    public static String validateTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }
        if (title.trim().length() > 100) {
            throw new IllegalArgumentException("Title must be 100 characters or less.");
        }
        return title.trim();
    }

    public static BigDecimal parseAmount(String input) {
        BigDecimal amount;
        try {
            amount = new BigDecimal(input.trim());
        } catch (NumberFormatException | NullPointerException e) {
            throw new IllegalArgumentException("Amount must be a number, for example 250 or 99.50.");
        }
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0.");
        }
        if (amount.scale() > 2) {
            throw new IllegalArgumentException("Amount can have at most 2 decimal places.");
        }
        return amount;
    }

    public static LocalDate parseDate(String input) {
        if (input == null || input.trim().isEmpty()) {
            return LocalDate.now();            // empty input means today
        }
        LocalDate date;
        try {
            date = LocalDate.parse(input.trim());   // expects yyyy-MM-dd
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Date must be in yyyy-MM-dd format, for example 2026-12-05.");
        }
        if (date.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Date cannot be in the future.");
        }
        return date;
    }

    public static String validateCategory(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Category is required.");
        }
        String category = input.trim().toUpperCase();
        if (!CATEGORIES.contains(category)) {
            throw new IllegalArgumentException("Category must be one of " + CATEGORIES);
        }
        return category;
    }
}