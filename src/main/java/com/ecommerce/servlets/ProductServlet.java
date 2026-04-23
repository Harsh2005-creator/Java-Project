package com.ecommerce.servlets;

import com.ecommerce.beans.ProductBean;
import com.ecommerce.dao.ProductDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

/**
 * ProductServlet - Shows products, handles search and category filter.
 * URL: /products
 */
@WebServlet("/products")
public class ProductServlet extends HttpServlet {

    private ProductDAO productDAO = new ProductDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Check if user is logged in
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login");
            return;
        }

        String search = request.getParameter("search");
        String category = request.getParameter("category");

        List<ProductBean> products;

        if (search != null && !search.trim().isEmpty()) {
            // Search by keyword
            products = productDAO.searchProducts(search.trim());
            request.setAttribute("searchTerm", search);
        } else if (category != null && !category.trim().isEmpty()) {
            // Filter by category
            products = productDAO.getProductsByCategory(category.trim());
            request.setAttribute("selectedCategory", category);
        } else {
            // Show all products
            products = productDAO.getAllProducts();
        }

        request.setAttribute("products", products);
        request.getRequestDispatcher("/products.jsp").forward(request, response);
    }
}
