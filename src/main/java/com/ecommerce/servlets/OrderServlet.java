package com.ecommerce.servlets;

import com.ecommerce.beans.CartBean;
import com.ecommerce.beans.OrderBean;
import com.ecommerce.beans.ProductBean;
import com.ecommerce.dao.CartDAO;
import com.ecommerce.dao.OrderDAO;
import com.ecommerce.dao.ProductDAO;
import com.ecommerce.rmi.PaymentService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.List;
import java.util.logging.Logger;

/**
 * OrderServlet - Handles order placement with RMI payment processing.
 * URL: /order
 */
@WebServlet("/order")
public class OrderServlet extends HttpServlet {

    private static final Logger logger = Logger.getLogger(OrderServlet.class.getName());
    private OrderDAO orderDAO = new OrderDAO();
    private CartDAO cartDAO = new CartDAO();
    private ProductDAO productDAO = new ProductDAO();

    // GET - View order history
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login");
            return;
        }

        int userId = (int) session.getAttribute("userId");
        List<OrderBean> orders = orderDAO.getOrdersByUser(userId);
        request.setAttribute("orders", orders);
        request.getRequestDispatcher("/orders.jsp").forward(request, response);
    }

    // POST - Place a new order
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login");
            return;
        }

        int userId = (int) session.getAttribute("userId");
        String paymentMethod = request.getParameter("paymentMethod");

        // Step 1: Get cart items
        List<CartBean> cartItems = cartDAO.getCartByUser(userId);
        if (cartItems == null || cartItems.isEmpty()) {
            response.sendRedirect("cart?error=Cart+is+empty");
            return;
        }

        // Step 2: Calculate total
        double totalAmount = 0;
        for (CartBean item : cartItems) {
            ProductBean product = productDAO.getProductById(item.getProductId());
            if (product != null) {
                totalAmount += product.getPrice() * item.getQuantity();
            }
        }

        // Step 3: Create order
        OrderBean order = new OrderBean(userId, totalAmount);

        // Step 4: Process payment via RMI (Distributed Processing!)
        boolean paymentSuccess = processPaymentViaRMI(0, totalAmount, paymentMethod);

        if (paymentSuccess) {
            order.setStatus("Confirmed");

            // Step 5: Save order to database
            boolean orderSaved = orderDAO.placeOrder(order);

            if (orderSaved) {
                // Step 6: Update product stock
                for (CartBean item : cartItems) {
                    ProductBean product = productDAO.getProductById(item.getProductId());
                    if (product != null) {
                        int newStock = product.getStock() - item.getQuantity();
                        productDAO.updateStock(item.getProductId(), Math.max(0, newStock));
                    }
                }

                // Step 7: Clear the cart
                cartDAO.clearCart(userId);

                session.setAttribute("orderSuccess", "Order placed successfully! Order ID: " + order.getOrderId());
                response.sendRedirect("order");
            } else {
                response.sendRedirect("cart?error=Order+placement+failed");
            }
        } else {
            // Payment failed
            response.sendRedirect("cart?error=Payment+failed.+Please+try+again.");
        }
    }

    /**
     * Connects to RMI Payment Server and processes payment.
     * This demonstrates DISTRIBUTED PROCESSING via RMI.
     */
    private boolean processPaymentViaRMI(int orderId, double amount, String method) {
        try {
            // Connect to RMI Registry on localhost port 1099
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);

            // Look up the PaymentService
            PaymentService paymentService = (PaymentService) registry.lookup("PaymentService");

            // Call remote method - this runs on a DIFFERENT JVM/server!
            String txnId = paymentService.generateTransactionId(orderId);
            boolean result = paymentService.processPayment(orderId, amount, method);

            if (result) {
                boolean validated = paymentService.validatePayment(txnId);
                logger.info("Payment processed via RMI | TxnID: " + txnId + " | Valid: " + validated);
                return validated;
            }
            return false;

        } catch (Exception e) {
            // RMI server not running - fallback to direct processing
            logger.warning("RMI server not available. Using direct payment: " + e.getMessage());
            return true; // For demo purposes, approve payment if RMI unavailable
        }
    }
}
