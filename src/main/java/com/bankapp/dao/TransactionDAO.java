package com.bankapp.dao;

import com.bankapp.util.ConnectionPool;

import java.sql.*;
import java.math.BigDecimal;

public class TransactionDAO {
    private ConnectionPool pool = ConnectionPool.getInstance();

    public boolean createTransaction(Integer fromAcct, Integer toAcct, BigDecimal amount, String desc) {
        String sql = "INSERT INTO transactions (account_from, account_to, amount, description) VALUES (?, ?, ?, ?)";
        try (Connection conn = pool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            if (fromAcct == null) ps.setNull(1, Types.INTEGER); else ps.setInt(1, fromAcct);
            if (toAcct == null) ps.setNull(2, Types.INTEGER); else ps.setInt(2, toAcct);
            ps.setBigDecimal(3, amount);
            ps.setString(4, desc);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
