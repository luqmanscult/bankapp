package com.bankapp.util;

import javax.naming.InitialContext;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

public class ConnectionPool {

    private static ConnectionPool pool = null;
    private static DataSource dataSource = null;

    private ConnectionPool() {
        try {
            InitialContext ic = new InitialContext();
            // This must match your context.xml resource name!
            dataSource = (DataSource) ic.lookup("java:/comp/env/jdbc/bankapp");
        } catch (Exception e) {
            e.printStackTrace(System.err);
        }
    }

    public static synchronized ConnectionPool getInstance() {
        if (pool == null) {
            pool = new ConnectionPool();
        }
        return pool;
    }

    public Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }

    public void freeConnection(Connection c) {
        if (c != null) {
            try {
                if (!c.getAutoCommit()) {
                    c.setAutoCommit(true);
                }
                c.close();
            } catch (Exception e) {
                e.printStackTrace(System.err);
            }
        }
    }
}
