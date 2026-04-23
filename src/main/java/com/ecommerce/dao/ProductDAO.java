package com.ecommerce.dao;

import com.ecommerce.beans.ProductBean;
import com.ecommerce.hibernate.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;
import java.util.logging.Logger;

/**
 * ProductDAO - Database operations for Products.
 */
public class ProductDAO {

    private static final Logger logger = Logger.getLogger(ProductDAO.class.getName());

    /**
     * Get all products
     */
    public List<ProductBean> getAllProducts() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM ProductBean", ProductBean.class).list();
        } catch (Exception e) {
            logger.severe("Error fetching products: " + e.getMessage());
            return null;
        }
    }

    /**
     * Get product by ID
     */
    public ProductBean getProductById(int productId) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(ProductBean.class, productId);
        } catch (Exception e) {
            logger.severe("Error fetching product by ID: " + e.getMessage());
            return null;
        }
    }

    /**
     * Search products by name (LIKE query)
     */
    public List<ProductBean> searchProducts(String keyword) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<ProductBean> query = session.createQuery(
                "FROM ProductBean WHERE name LIKE :keyword OR category LIKE :keyword", ProductBean.class);
            query.setParameter("keyword", "%" + keyword + "%");
            return query.list();
        } catch (Exception e) {
            logger.severe("Error searching products: " + e.getMessage());
            return null;
        }
    }

    /**
     * Get products by category
     */
    public List<ProductBean> getProductsByCategory(String category) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<ProductBean> query = session.createQuery(
                "FROM ProductBean WHERE category = :category", ProductBean.class);
            query.setParameter("category", category);
            return query.list();
        } catch (Exception e) {
            logger.severe("Error fetching by category: " + e.getMessage());
            return null;
        }
    }

    /**
     * Add a new product (Admin)
     */
    public boolean addProduct(ProductBean product) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.save(product);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            logger.severe("Error adding product: " + e.getMessage());
            return false;
        }
    }

    /**
     * Update product stock after order
     */
    public boolean updateStock(int productId, int newStock) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            ProductBean product = session.get(ProductBean.class, productId);
            if (product != null) {
                product.setStock(newStock);
                session.update(product);
                tx.commit();
                return true;
            }
            return false;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            logger.severe("Error updating stock: " + e.getMessage());
            return false;
        }
    }

    /**
     * Delete a product (Admin)
     */
    public boolean deleteProduct(int productId) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            ProductBean product = session.get(ProductBean.class, productId);
            if (product != null) {
                session.delete(product);
                tx.commit();
                return true;
            }
            return false;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            logger.severe("Error deleting product: " + e.getMessage());
            return false;
        }
    }
}
