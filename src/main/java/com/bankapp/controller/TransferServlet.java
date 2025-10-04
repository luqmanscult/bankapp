package com.bankapp.controller;

import com.bankapp.util.ConnectionPool;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;

public class TransferServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int accountFrom = Integer.parseInt(request.getParameter("account_from"));
        String recipientType = request.getParameter("recipient_type"); // internal/external
        String recipientInput = request.getParameter("recipient");
        double amount = Double.parseDouble(request.getParameter("amount"));
        String description = request.getParameter("description");

        ConnectionPool pool = ConnectionPool.getInstance();
        Connection conn = null;

        try {
            conn = pool.getConnection();
            conn.setAutoCommit(false);

            // 1️⃣ Check sender balance
            String checkBalance = "SELECT balance FROM accounts WHERE account_id = ?";
            PreparedStatement balStmt = conn.prepareStatement(checkBalance);
            balStmt.setInt(1, accountFrom);
            ResultSet balRs = balStmt.executeQuery();
            if (!balRs.next()) {
                response.getWriter().println("❌ Sender account not found!");
                return;
            }
            double currentBalance = balRs.getDouble("balance");
            if (currentBalance < amount) {
                response.getWriter().println("❌ Insufficient balance!");
                return;
            }

            int accountTo = 0; // used only for internal transfers
            boolean isInternal = recipientType.equals("internal");

            if (isInternal) {
                // 2️⃣ Internal transfer: find recipient account
                String getRecipient = "SELECT account_id FROM accounts WHERE account_number = ?";
                PreparedStatement getStmt = conn.prepareStatement(getRecipient);
                getStmt.setString(1, recipientInput);
                ResultSet rs = getStmt.executeQuery();

                if (!rs.next()) {
                    response.getWriter().println("❌ Recipient account not found!");
                    return;
                }
                accountTo = rs.getInt("account_id");

                // Deduct from sender
                String deduct = "UPDATE accounts SET balance = balance - ? WHERE account_id = ?";
                PreparedStatement deductStmt = conn.prepareStatement(deduct);
                deductStmt.setDouble(1, amount);
                deductStmt.setInt(2, accountFrom);
                deductStmt.executeUpdate();

                // Add to recipient
                String add = "UPDATE accounts SET balance = balance + ? WHERE account_id = ?";
                PreparedStatement addStmt = conn.prepareStatement(add);
                addStmt.setDouble(1, amount);
                addStmt.setInt(2, accountTo);
                addStmt.executeUpdate();
            } else {
                // External transfer: deduct only sender
                String deduct = "UPDATE accounts SET balance = balance - ? WHERE account_id = ?";
                PreparedStatement deductStmt = conn.prepareStatement(deduct);
                deductStmt.setDouble(1, amount);
                deductStmt.setInt(2, accountFrom);
                deductStmt.executeUpdate();
            }

            // 3️⃣ Insert transaction record
            String insertTx = "INSERT INTO transactions (account_from, account_to, amount, description, recipient_identifier, is_internal) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement txStmt = conn.prepareStatement(insertTx);
            txStmt.setInt(1, accountFrom);
            txStmt.setObject(2, isInternal ? accountTo : null);
            txStmt.setDouble(3, amount);
            txStmt.setString(4, description);
            txStmt.setString(5, recipientInput); // account number or phone
            txStmt.setBoolean(6, isInternal);
            txStmt.executeUpdate();

            conn.commit();
            response.sendRedirect("dashboard.jsp?success=transfer");

        } catch (SQLException e) {
            try { if (conn != null) conn.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
            e.printStackTrace();
            response.getWriter().println("Error during transfer: " + e.getMessage());
        } finally {
            pool.freeConnection(conn);
        }
    }
}
