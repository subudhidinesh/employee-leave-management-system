package com.leavemanagement.servlet;

import com.leavemanagement.dao.LeaveDao;
import com.leavemanagement.model.Employee;
import com.leavemanagement.model.LeaveRequest;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/viewLeaves")
public class ViewLeaveServlet extends HttpServlet {
    private LeaveDao leaveDao;

    @Override
    public void init() {
        leaveDao = new LeaveDao();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
            
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("loggedUser") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        Employee employee = (Employee) session.getAttribute("loggedUser");
        List<LeaveRequest> leaves;

        if ("ADMIN".equalsIgnoreCase(employee.getRole())) {
            // Admin can view all leaves
            leaves = leaveDao.getAllLeaves();
            request.setAttribute("leaveList", leaves);
            request.getRequestDispatcher("adminPanel.jsp").forward(request, response);
        } else {
            // Employee view only their leaves
            leaves = leaveDao.getLeavesByEmployee(employee.getId());
            request.setAttribute("leaveList", leaves);
            request.getRequestDispatcher("viewLeaves.jsp").forward(request, response);
        }
    }
}
