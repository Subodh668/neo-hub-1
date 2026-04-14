<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"/>
  <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
  <title>Login — NEO-HUB</title>
  <%@ include file="import.jsp" %>
</head>
<body class="auth-page">

<div class="auth-container">
  <div class="auth-left">
    <div class="auth-brand">
      <i class="fas fa-microchip"></i>
      <h1>NEO-HUB</h1>
      <p>IoT Equipment & Project Marketplace</p>
    </div>
    <div class="auth-features">
      <div class="feature-item">
        <i class="fas fa-microchip"></i>
        <span>Arduino, ESP32 & More</span>
      </div>
      <div class="feature-item">
        <i class="fas fa-truck"></i>
        <span>Fast Delivery Across Nepal</span>
      </div>
      <div class="feature-item">
        <i class="fas fa-star"></i>
        <span>Earn Reward Points</span>
      </div>
      <div class="feature-item">
        <i class="fas fa-shield-alt"></i>
        <span>Secure Khalti Payment</span>
      </div>
    </div>
  </div>

  <div class="auth-right">
    <div class="auth-card">
      <h2>Welcome Back!</h2>
      <p class="auth-subtitle">Sign in to your NEO-HUB account</p>

      <!-- Alerts -->
      <c:if test="${not empty error}">
        <div class="alert alert-danger">
          <i class="fas fa-exclamation-circle"></i> ${error}
        </div>
      </c:if>
      <c:if test="${not empty success}">
        <div class="alert alert-success">
          <i class="fas fa-check-circle"></i> ${success}
        </div>
      </c:if>

      <form action="${pageContext.request.contextPath}/login"
            method="post" class="auth-form">

        <div class="form-group">
          <label for="email">
            <i class="fas fa-envelope"></i> Email Address
          </label>
          <input type="email" id="email" name="email"
                 placeholder="you@example.com" required
                 value="${param.email}"/>
        </div>

        <div class="form-group">
          <label for="password">
            <i class="fas fa-lock"></i> Password
          </label>
          <div class="input-password">
            <input type="password" id="password" name="password"
                   placeholder="Enter your password" required/>
            <button type="button" class="toggle-password"
                    onclick="togglePassword('password')">
              <i class="fas fa-eye" id="eyeIcon"></i>
            </button>
          </div>
        </div>

        <button type="submit" class="btn btn-primary btn-full">
          <i class="fas fa-sign-in-alt"></i> Login
        </button>
      </form>

      <p class="auth-switch">
        Don't have an account?
        <a href="${pageContext.request.contextPath}/register">
          Create one here
        </a>
      </p>
    </div>
  </div>
</div>

<script>
  function togglePassword(id) {
    const input   = document.getElementById(id);
    const icon    = document.getElementById('eyeIcon');
    if (input.type === 'password') {
      input.type  = 'text';
      icon.classList.replace('fa-eye','fa-eye-slash');
    } else {
      input.type  = 'password';
      icon.classList.replace('fa-eye-slash','fa-eye');
    }
  }
</script>
</body>
</html>