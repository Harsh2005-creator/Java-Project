<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.ecommerce.beans.ProductBean" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Products - ShopKart</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<!-- NAVBAR -->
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
    <!-- Page Header -->
    <div class="page-header">
        <h1>All Products</h1>

        <!-- Search Form -->
        <form action="products" method="get" class="search-bar">
            <input type="text" name="search" placeholder="Search products..."
                   value="<%= request.getAttribute("searchTerm") != null ? request.getAttribute("searchTerm") : "" %>">
            <button type="submit" class="btn btn-primary btn-sm">Search</button>
            <a href="products" class="btn btn-sm" style="background: var(--light);">Clear</a>
        </form>
    </div>

    <!-- Category Filter -->
    <div style="display: flex; gap: 0.75rem; margin-bottom: 1.5rem; flex-wrap: wrap;">
        <a href="products" class="btn btn-sm" style="background: var(--primary); color: white;">All</a>
        <a href="products?category=Electronics" class="btn btn-sm" style="background: var(--light);">📱 Electronics</a>
        <a href="products?category=Footwear" class="btn btn-sm" style="background: var(--light);">👟 Footwear</a>
        <a href="products?category=Clothing" class="btn btn-sm" style="background: var(--light);">👕 Clothing</a>
        <a href="products?category=Food" class="btn btn-sm" style="background: var(--light);">🍵 Food</a>
    </div>

    <!-- Error message if any -->
    <% if (request.getParameter("error") != null) { %>
        <div class="alert alert-error">⚠️ <%= request.getParameter("error") %></div>
    <% } %>

    <!-- Product Grid -->
    <%
        List<ProductBean> products = (List<ProductBean>) request.getAttribute("products");
        if (products != null && !products.isEmpty()) {
    %>
    <div class="products-grid">
        <% for (ProductBean product : products) {
            // Choose emoji based on category
            String emoji = "📦";
            if ("Electronics".equals(product.getCategory())) emoji = "📱";
            else if ("Footwear".equals(product.getCategory())) emoji = "👟";
            else if ("Clothing".equals(product.getCategory())) emoji = "👕";
            else if ("Food".equals(product.getCategory())) emoji = "🍵";
        %>
        <div class="product-card">
            <div class="product-img"><%= emoji %></div>
            <div class="product-body">
                <div class="product-category"><%= product.getCategory() %></div>
                <div class="product-name"><%= product.getName() %></div>
                <div class="product-desc"><%= product.getDescription() != null ? product.getDescription() : "" %></div>
                <div class="product-footer">
                    <div class="product-price">₹<%= String.format("%,.0f", product.getPrice()) %></div>
                    <span class="stock-badge"><%= product.getStock() %> left</span>
                </div>

                <!-- Add to Cart Form -->
                <% if (product.getStock() > 0) { %>
                <form action="cart" method="post" style="margin-top: 1rem; display: flex; gap: 0.5rem;">
                    <input type="hidden" name="productId" value="<%= product.getProductId() %>">
                    <input type="number" name="quantity" value="1" min="1" max="<%= product.getStock() %>"
                           class="form-control" style="width: 70px; padding: 0.4rem 0.6rem;">
                    <button type="submit" class="btn btn-primary btn-sm" style="flex: 1;">Add to Cart</button>
                </form>
                <% } else { %>
                <div class="alert alert-error" style="margin-top: 0.75rem; font-size: 0.8rem; padding: 0.5rem 0.75rem;">
                    Out of Stock
                </div>
                <% } %>
            </div>
        </div>
        <% } %>
    </div>

    <% } else { %>
    <div class="card" style="text-align: center; padding: 4rem;">
        <div style="font-size: 3rem; margin-bottom: 1rem;">🔍</div>
        <h3 style="font-family: 'Syne', sans-serif;">No products found</h3>
        <p style="color: #6b7280; margin-top: 0.5rem;">Try a different search term or category</p>
        <a href="products" class="btn btn-primary" style="margin-top: 1rem;">View All Products</a>
    </div>
    <% } %>
</div>

<footer>
    <p>ShopKart &copy; 2024 | Advanced Java Programming Mini Project</p>
</footer>

</body>
</html>
