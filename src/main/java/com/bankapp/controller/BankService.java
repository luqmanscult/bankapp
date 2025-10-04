package com.bankapp.controller;

import com.bankapp.dao.AccountDAO;
import com.bankapp.dao.TransactionDAO;
import com.bankapp.util.ConnectionPool;

import java.sql.Connection;
import java.sql.SQLException;
import java.math.BigDecimal;

public class BankService {
    private AccountDAO accountDAO = new AccountDAO();
    private TransactionDAO transactionDAO = new TransactionDAO();
    private ConnectionPool pool = ConnectionPool.getInstance();

    // Transfer money between accounts (atomic)
    public boolean transfer(int fromAcct, int toAcct, BigDecimal amount) {
        try (Connection conn = pool.getConnection()) {
            conn.setAutoCommit(false);

            // Check balances
            BigDecimal fromBalance = accountDAO.getBalance(fromAcct);
            if (fromBalance.compareTo(amount) < 0) {
                System.out.println("Insufficient funds!");
                return false;
            }

            // Update balances
            accountDAO.updateBalance(conn, fromAcct, fromBalance.subtract(amount));
            BigDecimal toBalance = accountDAO.getBalance(toAcct);
            accountDAO.updateBalance(conn, toAcct, toBalance.add(amount));

            // Log transaction
            transactionDAO.createTransaction(fromAcct, toAcct, amount, "Transfer");

            conn.commit();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
