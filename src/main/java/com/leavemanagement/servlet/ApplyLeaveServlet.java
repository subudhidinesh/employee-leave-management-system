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
import java.sql.Date;

@WebServlet("/applyLeave")
public class ApplyLeaveServlet extends HttpServlet {
    private LeaveDao leaveDao;

    @Override
    public void init() {
        leaveDao = new LeaveDao();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
            
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("loggedUser") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        Employee employee = (Employee) session.getAttribute("loggedUser");
        String fromDateStr = request.getParameter("fromDate");
        String toDateStr = request.getParameter("toDate");
        String reason = request.getParameter("reason");

        try {
            LeaveRequest leaveRequest = new LeaveRequest();
            leaveRequest.setEmployee(employee);
            leaveRequest.setFromDate(Date.valueOf(fromDateStr));
            leaveRequest.setToDate(Date.valueOf(toDateStr));
            leaveRequest.setReason(reason);
            leaveRequest.setStatus("Pending");

            boolean success = leaveDao.applyLeave(leaveRequest);

            if (success) {
                response.sendRedirect("viewLeaves"); // Routes to ViewLeaveServlet
            } else {
                request.setAttribute("error", "Failed to apply for leave. Please try again.");
                request.getRequestDispatcher("applyLeave.jsp").forward(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Invalid date format.");
            request.getRequestDispatcher("applyLeave.jsp").forward(request, response);
        }
    }
}
