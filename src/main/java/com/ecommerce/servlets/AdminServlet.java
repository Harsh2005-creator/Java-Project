package com.ecommerce.servlets;

import com.ecommerce.beans.ProductBean;
import com.ecommerce.dao.OrderDAO;
import com.ecommerce.dao.ProductDAO;
import com.ecommerce.dao.UserDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * AdminServlet - Admin dashboard for managing products, users, orders.
 * URL: /admin
 */
@WebServlet("/admin")
public class AdminServlet extends HttpServlet {

    private ProductDAO productDAO = new ProductDAO();
    private OrderDAO orderDAO = new OrderDAO();
    private UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Check login AND admin role
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login");
            return;
        }
        if (!"admin".equals(session.getAttribute("userRole"))) {
            response.sendRedirect("products?error=Access+denied");
            return;
        }

        // Load dashboard data
        request.setAttribute("products", productDAO.getAllProducts());
        request.setAttribute("orders", orderDAO.getAllOrders());
        request.setAttribute("users", userDAO.getAllUsers());
        request.setAttribute("revenue", orderDAO.getTotalRevenue());

        request.getRequestDispatcher("/admin.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Admin auth check
        HttpSession session = request.getSession(false);
        if (session == null || !"admin".equals(session.getAttribute("userRole"))) {
            response.sendRedirect("login");
            return;
        }

        String action = request.getParameter("action");

        if ("addProduct".equals(action)) {
            // Add new product
            String name = request.getParameter("name");
            double price = Double.parseDouble(request.getParameter("price"));
            int stock = Integer.parseInt(request.getParameter("stock"));
            String category = request.getParameter("category");
            String description = request.getParameter("description");

            ProductBean product = new ProductBean(name, price, stock, category, description);
            productDAO.addProduct(product);

        } else if ("deleteProduct".equals(action)) {
            // Delete product
            int productId = Integer.parseInt(request.getParameter("productId"));
            productDAO.deleteProduct(productId);

        } else if ("updateOrderStatus".equals(action)) {
            // Update order status
            int orderId = Integer.parseInt(request.getParameter("orderId"));
            String status = request.getParameter("status");
            orderDAO.updateOrderStatus(orderId, status);
        }

        response.sendRedirect("admin");
    }
}
