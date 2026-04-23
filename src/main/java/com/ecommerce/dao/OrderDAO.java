package com.ecommerce.dao;

import com.ecommerce.beans.OrderBean;
import com.ecommerce.hibernate.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;
import java.util.logging.Logger;

/**
 * OrderDAO - Database operations for Orders.
 */
public class OrderDAO {

    private static final Logger logger = Logger.getLogger(OrderDAO.class.getName());

    /**
     * Place a new order
     */
    public boolean placeOrder(OrderBean order) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(order);
            tx.commit();
            logger.info("Order placed for UserID: " + order.getUserId());
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            logger.severe("Error placing order: " + e.getMessage());
            return false;
        }
    }

    /**
     * Get all orders for a specific user
     */
    public List<OrderBean> getOrdersByUser(int userId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<OrderBean> query = session.createQuery(
                "FROM OrderBean WHERE userId = :uid ORDER BY orderDate DESC", OrderBean.class);
            query.setParameter("uid", userId);
            return query.list();
        } catch (Exception e) {
            logger.severe("Error fetching orders: " + e.getMessage());
            return null;
        }
    }

    /**
     * Get all orders (Admin)
     */
    public List<OrderBean> getAllOrders() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                "FROM OrderBean ORDER BY orderDate DESC", OrderBean.class).list();
        } catch (Exception e) {
            logger.severe("Error fetching all orders: " + e.getMessage());
            return null;
        }
    }

    /**
     * Update order status (Admin - e.g., Pending → Shipped → Delivered)
     */
    public boolean updateOrderStatus(int orderId, String status) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            OrderBean order = session.get(OrderBean.class, orderId);
            if (order != null) {
                order.setStatus(status);
                session.update(order);
                tx.commit();
                return true;
            }
            return false;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            logger.severe("Error updating order status: " + e.getMessage());
            return false;
        }
    }

    /**
     * Get total revenue (Admin analytics)
     */
    public double getTotalRevenue() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Double> query = session.createQuery(
                "SELECT SUM(o.totalAmount) FROM OrderBean o WHERE o.status != 'Cancelled'", Double.class);
            Double result = query.uniqueResult();
            return result != null ? result : 0.0;
        } catch (Exception e) {
            logger.severe("Error calculating revenue: " + e.getMessage());
            return 0.0;
        }
    }
}
