package com.bhumika.expensetracker.db;

import com.bhumika.expensetracker.dao.ExpenseDAO;
import com.bhumika.expensetracker.service.ExpenseService;

public class TestConnection {
    public static void main(String[] args) throws Exception {
        ExpenseService service = new ExpenseService(new ExpenseDAO());

        // Valid input: should be saved
        int id = service.addExpense("Lunch", "food", "150", "");
        System.out.println("Saved with id " + id);

        // Invalid inputs: each should print a friendly error
        String[][] badInputs = {
            {"Bus", "TRAVEL", "abc", ""},
            {"Bus", "TRAVEL", "-50", ""},
            {"Bus", "PETS",   "50",  ""},
            {"Bus", "TRAVEL", "50",  "05-12-2026"},
            {"",    "TRAVEL", "50",  ""}
        };
        for (String[] in : badInputs) {
            try {
                service.addExpense(in[0], in[1], in[2], in[3]);
            } catch (IllegalArgumentException e) {
                System.out.println("Rejected: " + e.getMessage());
            }
        }
    }
}