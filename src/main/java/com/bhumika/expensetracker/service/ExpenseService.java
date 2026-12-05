package com.bhumika.expensetracker.service;

import com.bhumika.expensetracker.dao.ExpenseDAO;
import com.bhumika.expensetracker.model.Expense;
import com.bhumika.expensetracker.util.ExpenseValidator;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public class ExpenseService {

    private final ExpenseDAO dao;

    public ExpenseService(ExpenseDAO dao) {
        this.dao = dao;
    }

    public int addExpense(String title, String category, String amount, String date) throws SQLException {
        Expense e = new Expense(
                ExpenseValidator.validateTitle(title),
                ExpenseValidator.validateCategory(category),
                ExpenseValidator.parseAmount(amount),
                ExpenseValidator.parseDate(date));
        return dao.addExpense(e);
    }

    public boolean updateExpense(int id, String title, String category, String amount, String date) throws SQLException {
        Expense e = new Expense(id,
                ExpenseValidator.validateTitle(title),
                ExpenseValidator.validateCategory(category),
                ExpenseValidator.parseAmount(amount),
                ExpenseValidator.parseDate(date));
        return dao.updateExpense(e);
    }

    public boolean deleteExpense(int id) throws SQLException {
        return dao.deleteExpense(id);
    }

    public List<Expense> getAllExpenses() throws SQLException {
        return dao.getAllExpenses();
    }

    public List<Expense> getExpensesByMonth(int year, int month) throws SQLException {
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("Month must be between 1 and 12.");
        }
        return dao.getExpensesByMonth(year, month);
    }

    public Map<String, BigDecimal> getCategorySummary(int year, int month) throws SQLException {
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("Month must be between 1 and 12.");
        }
        return dao.getCategorySummary(year, month);
    }

    // Adds up the amounts in a list (static, so it can be tested without a database)
    public static BigDecimal calculateTotal(List<Expense> expenses) {
        BigDecimal total = BigDecimal.ZERO;
        for (Expense e : expenses) {
            total = total.add(e.getAmount());
        }
        return total;
    }
}