package com.leavemanagement.dao;

import com.leavemanagement.model.LeaveRequest;
import com.leavemanagement.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class LeaveDao {

    // Apply for leave
    public boolean applyLeave(LeaveRequest leaveRequest) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(leaveRequest);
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

    // Get all leaves for a specific employee
    public List<LeaveRequest> getLeavesByEmployee(int employeeId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<LeaveRequest> query = session.createQuery("from LeaveRequest where employee.id = :employeeId", LeaveRequest.class);
            query.setParameter("employeeId", employeeId);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // Get all leave requests (for Admin)
    public List<LeaveRequest> getAllLeaves() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from LeaveRequest", LeaveRequest.class).list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // Update leave status
    public boolean updateLeaveStatus(int leaveId, String status) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            LeaveRequest leaveRequest = session.get(LeaveRequest.class, leaveId);
            if (leaveRequest != null) {
                leaveRequest.setStatus(status);
                session.update(leaveRequest);
            }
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
}
