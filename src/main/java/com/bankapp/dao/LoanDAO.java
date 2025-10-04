package com.bankapp.dao;

import com.bankapp.util.ConnectionPool;
import java.sql.*;
import java.math.BigDecimal;

public class LoanDAO {
    private ConnectionPool pool = ConnectionPool.getInstance();

    // Create a loan request
    public boolean requestLoan(int userId, BigDecimal amount, String status) {
        String sql = "INSERT INTO loans (user_id, amount, status) VALUES (?, ?, ?)";
        try (Connection conn = pool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setBigDecimal(2, amount);
            ps.setString(3, status); // e.g. "PENDING"
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Approve or reject loan
    public boolean updateLoanStatus(int loanId, String status) {
        String sql = "UPDATE loans SET status=? WHERE id=?";
        try (Connection conn = pool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status); // APPROVED / REJECTED
            ps.setInt(2, loanId);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Repay a loan
    public boolean repayLoan(int loanId, BigDecimal repayment) {
        String sql = "UPDATE loans SET amount = amount - ? WHERE id=?";
        try (Connection conn = pool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setBigDecimal(1, repayment);
            ps.setInt(2, loanId);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
