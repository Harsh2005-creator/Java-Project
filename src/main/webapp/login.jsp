<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login - ShopKart</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body style="background: var(--bg);">

<nav class="navbar">
    <a href="index.jsp" class="logo">Shop<span>Kart</span></a>
    <div class="nav-links">
        <a href="register">Register</a>
    </div>
</nav>

<div class="auth-wrapper">
    <div class="auth-card">
        <h2>Welcome back</h2>
        <p>Login to your ShopKart account</p>

        <!-- Error / Success Messages -->
        <% if (request.getParameter("error") != null) { %>
            <div class="alert alert-error">⚠️ <%= request.getParameter("error") %></div>
        <% } %>
        <% if (request.getParameter("success") != null) { %>
            <div class="alert alert-success">✅ <%= request.getParameter("success") %></div>
        <% } %>

        <!-- Login Form -->
        <form action="login" method="post">
            <div class="form-group">
                <label for="email">Email Address</label>
                <input type="email" id="email" name="email" class="form-control"
                       placeholder="you@example.com" required>
            </div>
            <div class="form-group">
                <label for="password">Password</label>
                <input type="password" id="password" name="password" class="form-control"
                       placeholder="••••••••" required>
            </div>
            <button type="submit" class="btn btn-primary" style="width: 100%; margin-top: 0.5rem;">
                Login →
            </button>
        </form>

        <p style="text-align: center; margin-top: 1.5rem; color: #6b7280; font-size: 0.9rem;">
            Don't have an account? <a href="register" style="color: #e94560; font-weight: 600;">Register here</a>
        </p>

        <!-- Demo credentials -->
        <div class="alert alert-info" style="margin-top: 1.2rem; font-size: 0.82rem;">
            <strong>Demo credentials:</strong><br>
            👤 User: rahul@gmail.com / user123<br>
            🔧 Admin: admin@shop.com / admin123
        </div>
    </div>
</div>

</body>
</html>
