<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.ecommerce.beans.CartBean" %>
<%@ page import="com.ecommerce.beans.ProductBean" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Cart - ShopKart</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<nav class="navbar">
    <a href="index.jsp" class="logo">Shop<span>Kart</span></a>
    <div class="nav-links">
        <a href="products">Products</a>
        <a href="cart">🛒 Cart</a>
        <a href="order">My Orders</a>
        <a href="logout" class="btn-accent">Logout</a>
    </div>
</nav>

<div class="container">
    <div class="page-header">
        <h1>🛒 Your Cart</h1>
        <a href="products" class="btn btn-sm" style="background: var(--light);">← Continue Shopping</a>
    </div>

    <% if (request.getParameter("error") != null) { %>
        <div class="alert alert-error">⚠️ <%= request.getParameter("error") %></div>
    <% } %>

    <%
        List<Object[]> cartDetails = (List<Object[]>) request.getAttribute("cartDetails");
        Double total = (Double) request.getAttribute("total");

        if (cartDetails != null && !cartDetails.isEmpty()) {
    %>

    <div class="card">
        <div class="table-wrap">
            <table>
                <thead>
                    <tr>
                        <th>Product</th>
                        <th>Category</th>
                        <th>Price</th>
                        <th>Quantity</th>
                        <th>Subtotal</th>
                        <th>Action</th>
                    </tr>
                </thead>
                <tbody>
                    <% for (Object[] row : cartDetails) {
                        CartBean item = (CartBean) row[0];
                        ProductBean product = (ProductBean) row[1];
                        double subtotal = (Double) row[2];
                    %>
                    <tr>
                        <td><strong><%= product.getName() %></strong></td>
                        <td><span style="color: #e94560; font-size: 0.85rem;"><%= product.getCategory() %></span></td>
                        <td>₹<%= String.format("%,.0f", product.getPrice()) %></td>
                        <td><%= item.getQuantity() %></td>
                        <td><strong>₹<%= String.format("%,.0f", subtotal) %></strong></td>
                        <td>
                            <a href="cart?action=remove&cartId=<%= item.getCartId() %>"
                               class="btn btn-danger btn-sm"
                               onclick="return confirm('Remove this item?')">Remove</a>
                        </td>
                    </tr>
                    <% } %>
                </tbody>
            </table>
        </div>
    </div>

    <!-- Order Total & Checkout -->
    <div class="cart-total">
        <div class="total-label">Total Amount</div>
        <div class="total-amount">₹<%= String.format("%,.0f", total) %></div>
        <button onclick="document.getElementById('paymentModal').classList.add('active')"
                class="btn btn-primary" style="font-size: 1rem; padding: 0.9rem 2.5rem;">
            Proceed to Checkout →
        </button>
    </div>

    <!-- Payment Modal -->
    <div class="modal-overlay" id="paymentModal">
        <div class="modal">
            <button class="modal-close"
                    onclick="document.getElementById('paymentModal').classList.remove('active')">×</button>
            <h3>💳 Complete Payment</h3>
            <p style="color: #6b7280; margin-bottom: 1.5rem; font-size: 0.9rem;">
                Payment processed via RMI Distributed Service
            </p>

            <form action="order" method="post">
                <div class="form-group">
                    <label>Total Amount</label>
                    <div class="form-control" style="background: var(--light); font-weight: 700; color: #e94560;">
                        ₹<%= String.format("%,.0f", total) %>
                    </div>
                </div>
                <div class="form-group">
                    <label for="paymentMethod">Payment Method</label>
                    <select name="paymentMethod" id="paymentMethod" class="form-control">
                        <option value="UPI">UPI (GPay / PhonePe / Paytm)</option>
                        <option value="CARD">Credit / Debit Card</option>
                        <option value="NETBANKING">Net Banking</option>
                        <option value="COD">Cash on Delivery</option>
                    </select>
                </div>
                <button type="submit" class="btn btn-success" style="width: 100%; padding: 0.9rem;">
                    ✅ Place Order
                </button>
            </form>
        </div>
    </div>

    <% } else { %>
    <div class="card" style="text-align: center; padding: 4rem;">
        <div style="font-size: 4rem; margin-bottom: 1rem;">🛒</div>
        <h3 style="font-family: 'Syne', sans-serif;">Your cart is empty</h3>
        <p style="color: #6b7280; margin-top: 0.5rem;">Add some products to get started</p>
        <a href="products" class="btn btn-primary" style="margin-top: 1.5rem;">Browse Products</a>
    </div>
    <% } %>
</div>

<footer>
    <p>ShopKart &copy; 2024 | Advanced Java Programming Mini Project</p>
</footer>

</body>
</html>
