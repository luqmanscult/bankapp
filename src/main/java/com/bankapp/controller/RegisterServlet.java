package com.bankapp.controller;

import com.bankapp.util.ConnectionPool;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.*;
import java.util.Random;

public class RegisterServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String fullname = request.getParameter("full_name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        // ✅ Hash password securely using SHA-256 (simple but effective)
        String passwordHash = hashPassword(password);

        ConnectionPool pool = ConnectionPool.getInstance();
        Connection conn = null;

        try {
            conn = pool.getConnection();
            conn.setAutoCommit(false); // start transaction

            // 1️⃣ Insert user details (note: use password_hash instead of password)
            String insertUser = "INSERT INTO users (username, full_name, email, password_hash) VALUES (?, ?, ?, ?)";
            PreparedStatement userStmt = conn.prepareStatement(insertUser, Statement.RETURN_GENERATED_KEYS);
            userStmt.setString(1, username);
            userStmt.setString(2, fullname);
            userStmt.setString(3, email);
            userStmt.setString(4, passwordHash);
            userStmt.executeUpdate();

            // 2️⃣ Get generated user ID
            ResultSet rs = userStmt.getGeneratedKeys();
            int userId = 0;
            if (rs.next()) userId = rs.getInt(1);

            // 3️⃣ Generate random account number
            String accountNumber = "ACC" + (100000 + new Random().nextInt(900000));

            // 4️⃣ Insert into accounts table
            String insertAccount = "INSERT INTO accounts (user_id, account_number, balance) VALUES (?, ?, ?)";
            PreparedStatement accStmt = conn.prepareStatement(insertAccount);
            accStmt.setInt(1, userId);
            accStmt.setString(2, accountNumber);
            accStmt.setDouble(3, 1000.00); // default balance
            accStmt.executeUpdate();

            conn.commit(); // ✅ commit both inserts

            response.sendRedirect("login.jsp?success=registered");

        } catch (SQLException e) {
            try {
                if (conn != null) conn.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace(System.err);
            }
            e.printStackTrace(System.err);
            response.getWriter().println("Error: " + e.getMessage());
        } finally {
            pool.freeConnection(conn);
        }
    }

    // 🔐 Helper method to hash passwords using SHA-256
    private String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hashed = md.digest(password.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : hashed) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Error hashing password", e);
        }
    }
}
