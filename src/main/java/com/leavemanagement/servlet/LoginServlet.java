package com.leavemanagement.servlet;

import com.leavemanagement.dao.EmployeeDao;
import com.leavemanagement.model.Employee;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private EmployeeDao employeeDao;

    @Override
    public void init() {
        employeeDao = new EmployeeDao();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        Employee employee = employeeDao.loginEmployee(email, password);

        if (employee != null) {
            HttpSession session = request.getSession();
            session.setAttribute("loggedUser", employee);

            if ("ADMIN".equalsIgnoreCase(employee.getRole())) {
                response.sendRedirect("viewLeaves"); // Routes through ViewLeaveServlet to populate list
            } else {
                response.sendRedirect("dashboard.jsp");
            }
        } else {
            request.setAttribute("error", "Invalid Email or Password");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}
