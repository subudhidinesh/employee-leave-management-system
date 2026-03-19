package com.leavemanagement.dao;

import com.leavemanagement.model.Employee;
import com.leavemanagement.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class EmployeeDao {

    // Save an employee (Register)
    public boolean registerEmployee(Employee employee) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(employee);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return false;
        }
    }

    // Validate login
    public Employee loginEmployee(String email, String password) {
        Employee employee = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Employee> query = session.createQuery("from Employee where email = :email and password = :password", Employee.class);
            query.setParameter("email", email);
            query.setParameter("password", password);
            employee = query.uniqueResult();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return employee;
    }
    
    // Get Employee by Id
    public Employee getEmployeeById(int id) {
        Employee employee = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            employee = session.get(Employee.class, id);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return employee;
    }
}
