<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>ShopKart - Distributed E-Commerce</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<!-- NAVBAR -->
<nav class="navbar">
    <a href="index.jsp" class="logo">Shop<span>Kart</span></a>
    <div class="nav-links">
        <a href="login">Login</a>
        <a href="register" class="btn-accent">Register</a>
    </div>
</nav>

<!-- HERO SECTION -->
<section class="hero">
    <h1>Shop Smart,<br>Shop <span>Distributed</span></h1>
    <p>A multi-tier e-commerce platform built with JavaBeans, JSP, Hibernate & RMI</p>
    <a href="register" class="btn btn-primary">Get Started</a>
    <a href="login" class="btn btn-secondary">Login</a>
</section>

<!-- FEATURES SECTION -->
<div class="container">
    <div style="display: grid; grid-template-columns: repeat(auto-fill, minmax(250px, 1fr)); gap: 1.5rem; margin-top: 3rem;">

        <div class="card" style="text-align: center; padding: 2rem;">
            <div style="font-size: 2.5rem; margin-bottom: 1rem;">🛍️</div>
            <h3 style="font-family: 'Syne', sans-serif; font-size: 1.1rem; margin-bottom: 0.5rem;">Browse Products</h3>
            <p style="color: #6b7280; font-size: 0.9rem;">Search and filter products across multiple categories</p>
        </div>

        <div class="card" style="text-align: center; padding: 2rem;">
            <div style="font-size: 2.5rem; margin-bottom: 1rem;">🔒</div>
            <h3 style="font-family: 'Syne', sans-serif; font-size: 1.1rem; margin-bottom: 0.5rem;">Secure Auth</h3>
            <p style="color: #6b7280; font-size: 0.9rem;">Session-based authentication with role management</p>
        </div>

        <div class="card" style="text-align: center; padding: 2rem;">
            <div style="font-size: 2.5rem; margin-bottom: 1rem;">📡</div>
            <h3 style="font-family: 'Syne', sans-serif; font-size: 1.1rem; margin-bottom: 0.5rem;">RMI Payments</h3>
            <p style="color: #6b7280; font-size: 0.9rem;">Distributed payment processing via Java RMI</p>
        </div>

        <div class="card" style="text-align: center; padding: 2rem;">
            <div style="font-size: 2.5rem; margin-bottom: 1rem;">🗄️</div>
            <h3 style="font-family: 'Syne', sans-serif; font-size: 1.1rem; margin-bottom: 0.5rem;">Hibernate ORM</h3>
            <p style="color: #6b7280; font-size: 0.9rem;">Persistent data with Hibernate and MySQL</p>
        </div>

    </div>

    <!-- Architecture Info -->
    <div class="card" style="margin-top: 2rem; padding: 2rem;">
        <h2 style="font-family: 'Syne', sans-serif; margin-bottom: 1rem;">System Architecture</h2>
        <div style="display: grid; grid-template-columns: repeat(4, 1fr); gap: 1rem; text-align: center;">
            <div style="background: #f8f5f0; padding: 1rem; border-radius: 12px;">
                <div style="font-weight: 700; color: #e94560;">Presentation</div>
                <div style="font-size: 0.85rem; color: #6b7280; margin-top: 0.3rem;">JSP + Servlets</div>
            </div>
            <div style="background: #f8f5f0; padding: 1rem; border-radius: 12px;">
                <div style="font-weight: 700; color: #e94560;">Business</div>
                <div style="font-size: 0.85rem; color: #6b7280; margin-top: 0.3rem;">JavaBeans</div>
            </div>
            <div style="background: #f8f5f0; padding: 1rem; border-radius: 12px;">
                <div style="font-weight: 700; color: #e94560;">Persistence</div>
                <div style="font-size: 0.85rem; color: #6b7280; margin-top: 0.3rem;">Hibernate</div>
            </div>
            <div style="background: #f8f5f0; padding: 1rem; border-radius: 12px;">
                <div style="font-weight: 700; color: #e94560;">Distributed</div>
                <div style="font-size: 0.85rem; color: #6b7280; margin-top: 0.3rem;">RMI</div>
            </div>
        </div>
    </div>
</div>

<footer>
    <p>ShopKart &copy; 2024 | Advanced Java Programming Mini Project | MSIT, Department of IT</p>
</footer>

</body>
</html>
