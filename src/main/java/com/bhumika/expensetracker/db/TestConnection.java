package com.bhumika.expensetracker.db;

import com.bhumika.expensetracker.dao.ExpenseDAO;
import com.bhumika.expensetracker.model.Expense;

public class TestConnection {
    public static void main(String[] args) throws Exception {
        ExpenseDAO dao = new ExpenseDAO();

        System.out.println("--- All expenses ---");
        for (Expense e : dao.getAllExpenses()) {
            System.out.println(e);
        }

        System.out.println("--- December 2026 report ---");
        System.out.println(dao.getCategorySummary(2026, 12));
    }
}