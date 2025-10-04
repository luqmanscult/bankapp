package com.bankapp.dao;

import com.bankapp.util.ConnectionPool;
import java.sql.*;
import java.math.BigDecimal;

public class BillPaymentDAO {
    private ConnectionPool pool = ConnectionPool.getInstance();

    public boolean payBill(int accountId, String billType, BigDecimal amount) {
        String sql = "INSERT INTO bill_payments (account_id, bill_type, amount) VALUES (?, ?, ?)";
        try (Connection conn = pool.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, accountId);
            ps.setString(2, billType); // e.g. "Electricity"
            ps.setBigDecimal(3, amount);
            return ps.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
