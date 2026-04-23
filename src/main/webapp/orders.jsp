<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.ecommerce.beans.OrderBean" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>My Orders - ShopKart</title>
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
        <h1>📦 My Orders</h1>
        <a href="products" class="btn btn-primary btn-sm">Continue Shopping</a>
    </div>

    <!-- Success message after placing order -->
    <%
        String orderSuccess = (String) session.getAttribute("orderSuccess");
        if (orderSuccess != null) {
            session.removeAttribute("orderSuccess");
    %>
        <div class="alert alert-success">✅ <%= orderSuccess %></div>
    <% } %>

    <%
        List<OrderBean> orders = (List<OrderBean>) request.getAttribute("orders");
        if (orders != null && !orders.isEmpty()) {
    %>
    <div class="card">
        <div class="table-wrap">
            <table>
                <thead>
                    <tr>
                        <th>Order ID</th>
                        <th>Date</th>
                        <th>Amount</th>
                        <th>Status</th>
                    </tr>
                </thead>
                <tbody>
                    <% for (OrderBean order : orders) {
                        String badgeClass = "badge-pending";
                        if ("Confirmed".equals(order.getStatus())) badgeClass = "badge-confirmed";
                        else if ("Shipped".equals(order.getStatus())) badgeClass = "badge-shipped";
                        else if ("Delivered".equals(order.getStatus())) badgeClass = "badge-delivered";
                        else if ("Cancelled".equals(order.getStatus())) badgeClass = "badge-cancelled";
                    %>
                    <tr>
                        <td><strong>#<%= order.getOrderId() %></strong></td>
                        <td><%= order.getOrderDate() %></td>
                        <td><strong>₹<%= String.format("%,.0f", order.getTotalAmount()) %></strong></td>
                        <td><span class="badge <%= badgeClass %>"><%= order.getStatus() %></span></td>
                    </tr>
                    <% } %>
                </tbody>
            </table>
        </div>
    </div>

    <% } else { %>
    <div class="card" style="text-align: center; padding: 4rem;">
        <div style="font-size: 4rem; margin-bottom: 1rem;">📦</div>
        <h3 style="font-family: 'Syne', sans-serif;">No orders yet</h3>
        <p style="color: #6b7280; margin-top: 0.5rem;">Place your first order to see it here</p>
        <a href="products" class="btn btn-primary" style="margin-top: 1.5rem;">Shop Now</a>
    </div>
    <% } %>
</div>

<footer>
    <p>ShopKart &copy; 2024 | Advanced Java Programming Mini Project</p>
</footer>

</body>
</html>
