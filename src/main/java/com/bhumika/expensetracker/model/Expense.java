package com.bhumika.expensetracker.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Expense {

    private int id;
    private String title;
    private String category;
    private BigDecimal amount;
    private LocalDate date;

    // Used when creating a new expense (MySQL will generate the id)
    public Expense(String title, String category, BigDecimal amount, LocalDate date) {
        this.title = title;
        this.category = category;
        this.amount = amount;
        this.date = date;
    }

    // Used when reading an existing expense from the database
    public Expense(int id, String title, String category, BigDecimal amount, LocalDate date) {
        this(title, category, amount, date);
        this.id = id;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    @Override
    public String toString() {
        return String.format("%-4d %-14s %-25s %10s  %s", id, category, title, amount, date);
    }
}