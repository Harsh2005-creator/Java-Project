package com.ecommerce.dao;

import com.ecommerce.beans.UserBean;
import com.ecommerce.hibernate.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;
import java.util.logging.Logger;

/**
 * UserDAO - Data Access Object for User operations.
 * All database queries for Users go here.
 */
public class UserDAO {

    private static final Logger logger = Logger.getLogger(UserDAO.class.getName());

    /**
     * Save a new user to the database (Registration)
     */
    public boolean registerUser(UserBean user) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(user);
            tx.commit();
            logger.info("User registered: " + user.getEmail());
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            logger.severe("Error registering user: " + e.getMessage());
            return false;
        }
    }

    /**
     * Find a user by email and password (Login)
     */
    public UserBean loginUser(String email, String password) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<UserBean> query = session.createQuery(
                "FROM UserBean WHERE email = :email AND password = :password", UserBean.class);
            query.setParameter("email", email);
            query.setParameter("password", password);
            UserBean user = query.uniqueResult();
            logger.info("Login attempt for: " + email + " | Result: " + (user != null ? "Success" : "Failed"));
            return user;
        } catch (Exception e) {
            logger.severe("Error during login: " + e.getMessage());
            return null;
        }
    }

    /**
     * Check if email already exists (used during registration)
     */
    public boolean emailExists(String email) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Long> query = session.createQuery(
                "SELECT COUNT(u) FROM UserBean u WHERE u.email = :email", Long.class);
            query.setParameter("email", email);
            return query.uniqueResult() > 0;
        } catch (Exception e) {
            logger.severe("Error checking email: " + e.getMessage());
            return false;
        }
    }

    /**
     * Get all users (Admin use)
     */
    public List<UserBean> getAllUsers() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM UserBean", UserBean.class).list();
        } catch (Exception e) {
            logger.severe("Error fetching users: " + e.getMessage());
            return null;
        }
    }
}
