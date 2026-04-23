<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Register - ShopKart</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<nav class="navbar">
    <a href="index.jsp" class="logo">Shop<span>Kart</span></a>
    <div class="nav-links">
        <a href="login">Login</a>
    </div>
</nav>

<div class="auth-wrapper">
    <div class="auth-card">
        <h2>Create Account</h2>
        <p>Join ShopKart and start shopping</p>

        <% if (request.getParameter("error") != null) { %>
            <div class="alert alert-error">⚠️ <%= request.getParameter("error") %></div>
        <% } %>

        <form action="register" method="post">
            <div class="form-group">
                <label for="name">Full Name</label>
                <input type="text" id="name" name="name" class="form-control"
                       placeholder="Rahul Sharma" required>
            </div>
            <div class="form-group">
                <label for="email">Email Address</label>
                <input type="email" id="email" name="email" class="form-control"
                       placeholder="you@example.com" required>
            </div>
            <div class="form-group">
                <label for="password">Password</label>
                <input type="password" id="password" name="password" class="form-control"
                       placeholder="Min. 6 characters" required minlength="6">
            </div>
            <div class="form-group">
                <label for="confirmPassword">Confirm Password</label>
                <input type="password" id="confirmPassword" name="confirmPassword" class="form-control"
                       placeholder="Repeat password" required>
            </div>
            <button type="submit" class="btn btn-primary" style="width: 100%; margin-top: 0.5rem;">
                Create Account →
            </button>
        </form>

        <p style="text-align: center; margin-top: 1.5rem; color: #6b7280; font-size: 0.9rem;">
            Already have an account? <a href="login" style="color: #e94560; font-weight: 600;">Login here</a>
        </p>
    </div>
</div>

<script>
    // Client-side password match validation
    document.querySelector('form').addEventListener('submit', function(e) {
        const pass = document.getElementById('password').value;
        const confirm = document.getElementById('confirmPassword').value;
        if (pass !== confirm) {
            e.preventDefault();
            alert('Passwords do not match!');
        }
    });
</script>

</body>
</html>
