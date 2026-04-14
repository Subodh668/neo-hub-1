<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"/>
  <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
  <title>Register — NEO-HUB</title>
  <%@ include file="../common/import.jsp" %>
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
        <i class="fas fa-gift"></i>
        <span>Earn points on every purchase</span>
      </div>
      <div class="feature-item">
        <i class="fas fa-tag"></i>
        <span>Exclusive promo codes</span>
      </div>
      <div class="feature-item">
        <i class="fas fa-history"></i>
        <span>Track your orders easily</span>
      </div>
      <div class="feature-item">
        <i class="fas fa-headset"></i>
        <span>Dedicated support</span>
      </div>
    </div>
  </div>

  <div class="auth-right">
    <div class="auth-card">
      <h2>Create Account</h2>
      <p class="auth-subtitle">Join NEO-HUB today</p>

      <c:if test="${not empty error}">
        <div class="alert alert-danger">
          <i class="fas fa-exclamation-circle"></i> ${error}
        </div>
      </c:if>

      <form action="${pageContext.request.contextPath}/register"
            method="post" class="auth-form">

        <div class="form-group">
          <label><i class="fas fa-user"></i> Full Name</label>
          <input type="text" name="fullName"
                 placeholder="Your full name" required
                 value="${param.fullName}"/>
        </div>

        <div class="form-group">
          <label><i class="fas fa-envelope"></i> Email Address</label>
          <input type="email" name="email"
                 placeholder="you@example.com" required
                 value="${param.email}"/>
        </div>

        <div class="form-group">
          <label><i class="fas fa-phone"></i> Phone Number</label>
          <input type="text" name="phone"
                 placeholder="+977-98XXXXXXXX"
                 value="${param.phone}"/>
        </div>

        <div class="form-row">
          <div class="form-group">
            <label><i class="fas fa-lock"></i> Password</label>
            <div class="input-password">
              <input type="password" id="password" name="password"
                     placeholder="Min 6 characters" required/>
              <button type="button" class="toggle-password"
                      onclick="togglePw('password','eye1')">
                <i class="fas fa-eye" id="eye1"></i>
              </button>
            </div>
          </div>

          <div class="form-group">
            <label><i class="fas fa-lock"></i> Confirm Password</label>
            <div class="input-password">
              <input type="password" id="confirmPassword"
                     name="confirmPassword"
                     placeholder="Repeat password" required/>
              <button type="button" class="toggle-password"
                      onclick="togglePw('confirmPassword','eye2')">
                <i class="fas fa-eye" id="eye2"></i>
              </button>
            </div>
          </div>
        </div>

        <button type="submit" class="btn btn-primary btn-full">
          <i class="fas fa-user-plus"></i> Create Account
        </button>
      </form>

      <p class="auth-switch">
        Already have an account?
        <a href="${pageContext.request.contextPath}/login">Login here</a>
      </p>
    </div>
  </div>
</div>

<script>
  function togglePw(id, iconId) {
    const input = document.getElementById(id);
    const icon  = document.getElementById(iconId);
    if (input.type === 'password') {
      input.type = 'text';
      icon.classList.replace('fa-eye','fa-eye-slash');
    } else {
      input.type = 'password';
      icon.classList.replace('fa-eye-slash','fa-eye');
    }
  }
</script>
</body>
</html>