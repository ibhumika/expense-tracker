package com.bhumika.expensetracker.db;

import java.sql.Connection;

public class TestConnection {
    public static void main(String[] args) throws Exception {
        try (Connection con = DBConnection.getConnection()) {
            System.out.println("Connected to: " + con.getCatalog());
        }
    }
}