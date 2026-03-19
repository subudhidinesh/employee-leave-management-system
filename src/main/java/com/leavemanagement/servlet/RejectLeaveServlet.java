package com.leavemanagement.servlet;

import com.leavemanagement.dao.LeaveDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/rejectLeave")
public class RejectLeaveServlet extends HttpServlet {
    private LeaveDao leaveDao;

    @Override
    public void init() {
        leaveDao = new LeaveDao();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String leaveIdStr = request.getParameter("id");
        if (leaveIdStr != null) {
            int leaveId = Integer.parseInt(leaveIdStr);
            leaveDao.updateLeaveStatus(leaveId, "Rejected");
        }
        
        response.sendRedirect("viewLeaves");
    }
}
