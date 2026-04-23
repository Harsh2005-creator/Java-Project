package com.ecommerce.servlets;

import com.ecommerce.beans.CartBean;
import com.ecommerce.beans.ProductBean;
import com.ecommerce.dao.CartDAO;
import com.ecommerce.dao.ProductDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * CartServlet - Manages cart: view, add, remove.
 * URL: /cart
 */
@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    private CartDAO cartDAO = new CartDAO();
    private ProductDAO productDAO = new ProductDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Check login
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login");
            return;
        }

        int userId = (int) session.getAttribute("userId");
        String action = request.getParameter("action");

        // Handle "remove" action
        if ("remove".equals(action)) {
            int cartId = Integer.parseInt(request.getParameter("cartId"));
            cartDAO.removeFromCart(cartId);
            response.sendRedirect("cart");
            return;
        }

        // Fetch cart items
        List<CartBean> cartItems = cartDAO.getCartByUser(userId);

        // Enrich cart with product details and calculate total
        List<Object[]> cartDetails = new ArrayList<>();
        double total = 0;

        if (cartItems != null) {
            for (CartBean item : cartItems) {
                ProductBean product = productDAO.getProductById(item.getProductId());
                if (product != null) {
                    double subtotal = product.getPrice() * item.getQuantity();
                    total += subtotal;
                    cartDetails.add(new Object[]{item, product, subtotal});
                }
            }
        }

        request.setAttribute("cartDetails", cartDetails);
        request.setAttribute("total", total);
        request.getRequestDispatcher("/cart.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Check login
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login");
            return;
        }

        int userId = (int) session.getAttribute("userId");
        int productId = Integer.parseInt(request.getParameter("productId"));
        int quantity = Integer.parseInt(request.getParameter("quantity"));

        CartBean cart = new CartBean(userId, productId, quantity);
        boolean added = cartDAO.addToCart(cart);

        if (added) {
            response.sendRedirect("cart");
        } else {
            response.sendRedirect("products?error=Could+not+add+to+cart");
        }
    }
}
