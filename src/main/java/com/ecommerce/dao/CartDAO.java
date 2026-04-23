package com.ecommerce.dao;

import com.ecommerce.beans.CartBean;
import com.ecommerce.hibernate.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;
import java.util.logging.Logger;

/**
 * CartDAO - Database operations for Cart.
 */
public class CartDAO {

    private static final Logger logger = Logger.getLogger(CartDAO.class.getName());

    /**
     * Add item to cart
     */
    public boolean addToCart(CartBean cart) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();

            // Check if same product already in cart - update quantity
            Query<CartBean> query = session.createQuery(
                "FROM CartBean WHERE userId = :uid AND productId = :pid", CartBean.class);
            query.setParameter("uid", cart.getUserId());
            query.setParameter("pid", cart.getProductId());
            CartBean existing = query.uniqueResult();

            if (existing != null) {
                existing.setQuantity(existing.getQuantity() + cart.getQuantity());
                session.update(existing);
            } else {
                session.save(cart);
            }

            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            logger.severe("Error adding to cart: " + e.getMessage());
            return false;
        }
    }

    /**
     * Get all cart items for a user
     */
    public List<CartBean> getCartByUser(int userId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<CartBean> query = session.createQuery(
                "FROM CartBean WHERE userId = :uid", CartBean.class);
            query.setParameter("uid", userId);
            return query.list();
        } catch (Exception e) {
            logger.severe("Error fetching cart: " + e.getMessage());
            return null;
        }
    }

    /**
     * Remove item from cart
     */
    public boolean removeFromCart(int cartId) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            CartBean cart = session.get(CartBean.class, cartId);
            if (cart != null) {
                session.delete(cart);
                tx.commit();
                return true;
            }
            return false;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            logger.severe("Error removing from cart: " + e.getMessage());
            return false;
        }
    }

    /**
     * Clear all cart items for a user (after placing order)
     */
    public boolean clearCart(int userId) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            Query query = session.createQuery("DELETE FROM CartBean WHERE userId = :uid");
            query.setParameter("uid", userId);
            query.executeUpdate();
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            logger.severe("Error clearing cart: " + e.getMessage());
            return false;
        }
    }

    /**
     * Count items in cart for a user
     */
    public long getCartCount(int userId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Long> query = session.createQuery(
                "SELECT COUNT(c) FROM CartBean c WHERE c.userId = :uid", Long.class);
            query.setParameter("uid", userId);
            return query.uniqueResult();
        } catch (Exception e) {
            return 0;
        }
    }
}
