package com.bankapp.controller;

import com.bankapp.dao.LoanDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;

@WebServlet("/loan")
public class LoanServlet extends HttpServlet {
    private LoanDAO loanDAO = new LoanDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int userId = Integer.parseInt(request.getParameter("userId"));
        BigDecimal amount = new BigDecimal(request.getParameter("amount"));

        boolean success = loanDAO.requestLoan(userId, amount, "PENDING");

        if (success) {
            request.setAttribute("message", "Loan request submitted successfully!");
        } else {
            request.setAttribute("error", "Failed to request loan.");
        }
        request.getRequestDispatcher("loan.jsp").forward(request, response);
    }
}
