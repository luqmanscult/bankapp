package com.bankapp.controller;

import com.bankapp.dao.BillPaymentDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;

@WebServlet("/billpay")
public class BillPaymentServlet extends HttpServlet {
    private BillPaymentDAO billDAO = new BillPaymentDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int accountId = Integer.parseInt(request.getParameter("accountId"));
        String billType = request.getParameter("billType");
        BigDecimal amount = new BigDecimal(request.getParameter("amount"));

        boolean success = billDAO.payBill(accountId, billType, amount);

        if (success) {
            request.setAttribute("message", "Bill paid successfully!");
        } else {
            request.setAttribute("error", "Failed to pay bill.");
        }
        request.getRequestDispatcher("billpayment.jsp").forward(request, response);
    }
}
