//package com.bankapp.controller;
//
//import com.bankapp.dao.AccountDAO;
//import com.bankapp.model.User;
//import com.bankapp.model.Account;
//
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.*;
//import javax.servlet.ServletException;
//import java.io.IOException;
//
//
//public class DashboardServlet extends HttpServlet {
//    private AccountDAO accountDAO = new AccountDAO();
//
//    protected void doGet(javax.servlet.http.HttpServletRequest req, javax.servlet.http.HttpServletResponse resp) throws ServletException, IOException {
//        HttpSession session = req.getSession(false);
//        if (session == null || session.getAttribute("user") == null) {
//            resp.sendRedirect(req.getContextPath() + "/login.jsp");
//            return;
//        }
//        User u = (User) session.getAttribute("user");
//        Account a = accountDAO.getAccountByUserId(u.getId());
//        req.setAttribute("account", a);
//        req.getRequestDispatcher("/dashboard.jsp").forward(req, resp);
//    }
//}
