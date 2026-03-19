package com.leavemanagement.util;

import com.leavemanagement.model.Employee;
import com.leavemanagement.model.LeaveRequest;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;

public class HibernateUtil {
    private static SessionFactory sessionFactory;

    public static SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            try {
                Configuration configuration = new Configuration();
                // Load from hibernate.cfg.xml
                configuration.configure("hibernate.cfg.xml");
                
                // Add annotated classes
                configuration.addAnnotatedClass(Employee.class);
                configuration.addAnnotatedClass(LeaveRequest.class);

                ServiceRegistry serviceRegistry = new StandardServiceRegistryBuilder()
                    .applySettings(configuration.getProperties()).build();

                sessionFactory = configuration.buildSessionFactory(serviceRegistry);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return sessionFactory;
    }
}
