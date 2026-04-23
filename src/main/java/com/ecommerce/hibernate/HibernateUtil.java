package com.ecommerce.hibernate;

import com.ecommerce.beans.CartBean;
import com.ecommerce.beans.OrderBean;
import com.ecommerce.beans.ProductBean;
import com.ecommerce.beans.UserBean;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;

public class HibernateUtil {

    private static SessionFactory sessionFactory;

    private HibernateUtil() {}

    public static SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            try {
                Configuration configuration = new Configuration();

                // Manually add all bean classes
                configuration.addAnnotatedClass(UserBean.class);
                configuration.addAnnotatedClass(ProductBean.class);
                configuration.addAnnotatedClass(OrderBean.class);
                configuration.addAnnotatedClass(CartBean.class);

                // Load hibernate.cfg.xml
                configuration.configure("hibernate.cfg.xml");

                ServiceRegistry serviceRegistry = new StandardServiceRegistryBuilder()
                        .applySettings(configuration.getProperties()).build();

                sessionFactory = configuration.buildSessionFactory(serviceRegistry);
                System.out.println("✅ Hibernate SessionFactory created successfully.");

            } catch (Exception e) {
                System.err.println("❌ Error creating Hibernate SessionFactory: " + e.getMessage());
                e.printStackTrace();
                throw new ExceptionInInitializerError(e);
            }
        }
        return sessionFactory;
    }

    public static void shutdown() {
        if (sessionFactory != null) {
            sessionFactory.close();
        }
    }
}