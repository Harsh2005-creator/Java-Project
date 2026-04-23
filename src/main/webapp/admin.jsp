<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.ecommerce.beans.ProductBean" %>
<%@ page import="com.ecommerce.beans.OrderBean" %>
<%@ page import="com.ecommerce.beans.UserBean" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin Dashboard - ShopKart</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<nav class="navbar">
    <a href="index.jsp" class="logo">Shop<span>Kart</span> <span style="font-size:0.7rem; color:#f5a623; margin-left:4px;">ADMIN</span></a>
    <div class="nav-links">
        <a href="products">View Store</a>
        <a href="logout" class="btn-accent">Logout</a>
    </div>
</nav>

<div class="container">
    <div class="page-header">
        <h1>🛠️ Admin Dashboard</h1>
        <span style="color:#6b7280; font-size:0.9rem;">Welcome, <%= session.getAttribute("userName") %></span>
    </div>

    <%
        List<ProductBean> products = (List<ProductBean>) request.getAttribute("products");
        List<OrderBean>   orders   = (List<OrderBean>)   request.getAttribute("orders");
        List<UserBean>    users    = (List<UserBean>)     request.getAttribute("users");
        Double revenue = (Double) request.getAttribute("revenue");
        int productCount = products != null ? products.size() : 0;
        int orderCount   = orders   != null ? orders.size()   : 0;
        int userCount    = users    != null ? users.size()    : 0;
    %>

    <!-- Stats Cards -->
    <div class="stats-grid">
        <div class="stat-card">
            <div class="stat-value"><%= productCount %></div>
            <div class="stat-label">📦 Total Products</div>
        </div>
        <div class="stat-card">
            <div class="stat-value"><%= orderCount %></div>
            <div class="stat-label">🛒 Total Orders</div>
        </div>
        <div class="stat-card">
            <div class="stat-value"><%= userCount %></div>
            <div class="stat-label">👤 Registered Users</div>
        </div>
        <div class="stat-card">
            <div class="stat-value">₹<%= revenue != null ? String.format("%,.0f", revenue) : "0" %></div>
            <div class="stat-label">💰 Total Revenue</div>
        </div>
    </div>

    <!-- Tab Navigation -->
    <div style="display:flex; gap:0.5rem; margin-bottom:1.5rem; border-bottom:2px solid var(--border); padding-bottom:0.5rem;">
        <button onclick="showTab('products')" id="tab-products" class="tab-btn active-tab">📦 Products</button>
        <button onclick="showTab('orders')"   id="tab-orders"   class="tab-btn">🛒 Orders</button>
        <button onclick="showTab('users')"    id="tab-users"    class="tab-btn">👤 Users</button>
    </div>

    <style>
        .tab-btn {
            padding: 0.5rem 1.2rem;
            border: none;
            background: transparent;
            font-family: 'Syne', sans-serif;
            font-size: 0.9rem;
            font-weight: 600;
            cursor: pointer;
            color: #6b7280;
            border-radius: 8px;
            transition: all 0.2s;
        }
        .tab-btn:hover { background: var(--light); color: var(--primary); }
        .active-tab { background: var(--primary) !important; color: white !important; }
        .tab-panel { display: none; }
        .tab-panel.active { display: block; }
    </style>

    <!-- ========== PRODUCTS TAB ========== -->
    <div id="panel-products" class="tab-panel active">

        <!-- Add Product Button -->
        <div style="display:flex; justify-content:flex-end; margin-bottom:1rem;">
            <button onclick="document.getElementById('addProductModal').classList.add('active')"
                    class="btn btn-primary btn-sm">+ Add Product</button>
        </div>

        <div class="card">
            <div class="table-wrap">
                <table>
                    <thead>
                        <tr><th>ID</th><th>Name</th><th>Category</th><th>Price</th><th>Stock</th><th>Action</th></tr>
                    </thead>
                    <tbody>
                        <% if (products != null) { for (ProductBean p : products) { %>
                        <tr>
                            <td>#<%= p.getProductId() %></td>
                            <td><strong><%= p.getName() %></strong></td>
                            <td><span style="color:#e94560; font-size:0.85rem;"><%= p.getCategory() %></span></td>
                            <td>₹<%= String.format("%,.0f", p.getPrice()) %></td>
                            <td>
                                <span class="badge <%= p.getStock() > 0 ? "badge-confirmed" : "badge-cancelled" %>">
                                    <%= p.getStock() %>
                                </span>
                            </td>
                            <td>
                                <form action="admin" method="post" style="display:inline;"
                                      onsubmit="return confirm('Delete this product?')">
                                    <input type="hidden" name="action" value="deleteProduct">
                                    <input type="hidden" name="productId" value="<%= p.getProductId() %>">
                                    <button type="submit" class="btn btn-danger btn-sm">Delete</button>
                                </form>
                            </td>
                        </tr>
                        <% } } %>
                    </tbody>
                </table>
            </div>
        </div>
    </div>

    <!-- ========== ORDERS TAB ========== -->
    <div id="panel-orders" class="tab-panel">
        <div class="card">
            <div class="table-wrap">
                <table>
                    <thead>
                        <tr><th>Order ID</th><th>User ID</th><th>Date</th><th>Amount</th><th>Status</th><th>Update</th></tr>
                    </thead>
                    <tbody>
                        <% if (orders != null) { for (OrderBean o : orders) {
                            String bc = "badge-pending";
                            if ("Confirmed".equals(o.getStatus())) bc = "badge-confirmed";
                            else if ("Shipped".equals(o.getStatus())) bc = "badge-shipped";
                            else if ("Delivered".equals(o.getStatus())) bc = "badge-delivered";
                            else if ("Cancelled".equals(o.getStatus())) bc = "badge-cancelled";
                        %>
                        <tr>
                            <td><strong>#<%= o.getOrderId() %></strong></td>
                            <td>User #<%= o.getUserId() %></td>
                            <td><%= o.getOrderDate() %></td>
                            <td>₹<%= String.format("%,.0f", o.getTotalAmount()) %></td>
                            <td><span class="badge <%= bc %>"><%= o.getStatus() %></span></td>
                            <td>
                                <form action="admin" method="post" style="display:flex; gap:0.3rem;">
                                    <input type="hidden" name="action" value="updateOrderStatus">
                                    <input type="hidden" name="orderId" value="<%= o.getOrderId() %>">
                                    <select name="status" class="form-control" style="padding:0.3rem 0.5rem; font-size:0.8rem; width:130px;">
                                        <option value="Pending"   <%= "Pending".equals(o.getStatus())   ? "selected" : "" %>>Pending</option>
                                        <option value="Confirmed" <%= "Confirmed".equals(o.getStatus()) ? "selected" : "" %>>Confirmed</option>
                                        <option value="Shipped"   <%= "Shipped".equals(o.getStatus())   ? "selected" : "" %>>Shipped</option>
                                        <option value="Delivered" <%= "Delivered".equals(o.getStatus()) ? "selected" : "" %>>Delivered</option>
                                        <option value="Cancelled" <%= "Cancelled".equals(o.getStatus()) ? "selected" : "" %>>Cancelled</option>
                                    </select>
                                    <button type="submit" class="btn btn-sm btn-success">Update</button>
                                </form>
                            </td>
                        </tr>
                        <% } } %>
                    </tbody>
                </table>
            </div>
        </div>
    </div>

    <!-- ========== USERS TAB ========== -->
    <div id="panel-users" class="tab-panel">
        <div class="card">
            <div class="table-wrap">
                <table>
                    <thead>
                        <tr><th>ID</th><th>Name</th><th>Email</th><th>Role</th></tr>
                    </thead>
                    <tbody>
                        <% if (users != null) { for (UserBean u : users) { %>
                        <tr>
                            <td>#<%= u.getUserId() %></td>
                            <td><strong><%= u.getName() %></strong></td>
                            <td><%= u.getEmail() %></td>
                            <td>
                                <span class="badge <%= "admin".equals(u.getRole()) ? "badge-shipped" : "badge-confirmed" %>">
                                    <%= u.getRole() %>
                                </span>
                            </td>
                        </tr>
                        <% } } %>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</div>

<!-- ========== ADD PRODUCT MODAL ========== -->
<div class="modal-overlay" id="addProductModal">
    <div class="modal">
        <button class="modal-close" onclick="document.getElementById('addProductModal').classList.remove('active')">×</button>
        <h3>➕ Add New Product</h3>
        <form action="admin" method="post">
            <input type="hidden" name="action" value="addProduct">
            <div class="form-group">
                <label>Product Name</label>
                <input type="text" name="name" class="form-control" placeholder="e.g. Apple iPhone 15" required>
            </div>
            <div class="form-group">
                <label>Category</label>
                <select name="category" class="form-control" required>
                    <option value="Electronics">Electronics</option>
                    <option value="Footwear">Footwear</option>
                    <option value="Clothing">Clothing</option>
                    <option value="Food">Food</option>
                    <option value="Other">Other</option>
                </select>
            </div>
            <div class="form-group">
                <label>Price (₹)</label>
                <input type="number" name="price" class="form-control" placeholder="e.g. 49999" step="0.01" required>
            </div>
            <div class="form-group">
                <label>Stock Quantity</label>
                <input type="number" name="stock" class="form-control" placeholder="e.g. 100" required>
            </div>
            <div class="form-group">
                <label>Description</label>
                <input type="text" name="description" class="form-control" placeholder="Short product description">
            </div>
            <button type="submit" class="btn btn-primary" style="width:100%;">Add Product</button>
        </form>
    </div>
</div>

<footer>
    <p>ShopKart Admin &copy; 2024 | Advanced Java Programming Mini Project</p>
</footer>

<script>
    function showTab(tab) {
        // Hide all panels
        document.querySelectorAll('.tab-panel').forEach(p => p.classList.remove('active'));
        document.querySelectorAll('.tab-btn').forEach(b => b.classList.remove('active-tab'));
        // Show selected
        document.getElementById('panel-' + tab).classList.add('active');
        document.getElementById('tab-' + tab).classList.add('active-tab');
    }
</script>

</body>
</html>
