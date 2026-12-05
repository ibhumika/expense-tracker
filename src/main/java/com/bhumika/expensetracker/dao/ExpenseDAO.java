package com.bhumika.expensetracker.dao;

import com.bhumika.expensetracker.db.DBConnection;
import com.bhumika.expensetracker.model.Expense;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ExpenseDAO {

    // CREATE: insert a row and return the id MySQL generated
    public int addExpense(Expense e) throws SQLException {
        String sql = "INSERT INTO expense (title, category, amount, expense_date) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, e.getTitle());
            ps.setString(2, e.getCategory());
            ps.setBigDecimal(3, e.getAmount());
            ps.setDate(4, Date.valueOf(e.getDate()));
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                return keys.next() ? keys.getInt(1) : -1;
            }
        }
    }

    // READ: all expenses, newest first
    public List<Expense> getAllExpenses() throws SQLException {
        String sql = "SELECT id, title, category, amount, expense_date FROM expense ORDER BY expense_date DESC, id DESC";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            List<Expense> list = new ArrayList<>();
            while (rs.next()) {
                list.add(mapRow(rs));
            }
            return list;
        }
    }

    // READ: expenses of one month
    public List<Expense> getExpensesByMonth(int year, int month) throws SQLException {
        String sql = "SELECT id, title, category, amount, expense_date FROM expense "
                   + "WHERE YEAR(expense_date) = ? AND MONTH(expense_date) = ? "
                   + "ORDER BY expense_date";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, year);
            ps.setInt(2, month);
            try (ResultSet rs = ps.executeQuery()) {
                List<Expense> list = new ArrayList<>();
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
                return list;
            }
        }
    }

    // UPDATE: returns true if a row was changed
    public boolean updateExpense(Expense e) throws SQLException {
        String sql = "UPDATE expense SET title = ?, category = ?, amount = ?, expense_date = ? WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, e.getTitle());
            ps.setString(2, e.getCategory());
            ps.setBigDecimal(3, e.getAmount());
            ps.setDate(4, Date.valueOf(e.getDate()));
            ps.setInt(5, e.getId());
            return ps.executeUpdate() > 0;
        }
    }

    // DELETE: returns true if a row was deleted
    public boolean deleteExpense(int id) throws SQLException {
        String sql = "DELETE FROM expense WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    // REPORT: total spent per category in a month, biggest first
    public Map<String, BigDecimal> getCategorySummary(int year, int month) throws SQLException {
        String sql = "SELECT category, SUM(amount) AS total FROM expense "
                   + "WHERE YEAR(expense_date) = ? AND MONTH(expense_date) = ? "
                   + "GROUP BY category ORDER BY total DESC";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, year);
            ps.setInt(2, month);
            try (ResultSet rs = ps.executeQuery()) {
                Map<String, BigDecimal> summary = new LinkedHashMap<>();
                while (rs.next()) {
                    summary.put(rs.getString("category"), rs.getBigDecimal("total"));
                }
                return summary;
            }
        }
    }

    // Turns the current row of a ResultSet into an Expense object
    private Expense mapRow(ResultSet rs) throws SQLException {
        return new Expense(
                rs.getInt("id"),
                rs.getString("title"),
                rs.getString("category"),
                rs.getBigDecimal("amount"),
                rs.getDate("expense_date").toLocalDate());
    }
}