<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"/>
  <title>About Us — NEO-HUB</title>
  <%@ include file="import.jsp" %>
</head>
<body>
<%@ include file="navbar.jsp" %>

<div class="page-header">
  <div class="container">
    <h1><i class="fas fa-info-circle"></i> About NEO-HUB</h1>
    <p>Nepal's #1 IoT Marketplace</p>
  </div>
</div>

<div class="container mt-4">
  <div class="about-grid">
    <div class="about-content">
      <h2>Who We Are</h2>
      <p>NEO-HUB is Nepal's premier online marketplace for IoT
         (Internet of Things) components, Arduino boards, sensors,
         modules, and ready-made IoT project kits.</p>
      <p>We are passionate about technology and believe that
         everyone — from students to professionals — should have
         access to quality IoT components at affordable prices.</p>

      <h2 class="mt-4">Our Mission</h2>
      <p>To make IoT technology accessible across Nepal by providing
         quality components, expert support, and fast delivery
         to all 77 districts.</p>

      <h2 class="mt-4">What We Offer</h2>
      <ul class="about-list">
        <li><i class="fas fa-check"></i> Arduino Uno, Mega, Nano boards</li>
        <li><i class="fas fa-check"></i> ESP32 and ESP8266 modules</li>
        <li><i class="fas fa-check"></i> Temperature, motion, light sensors</li>
        <li><i class="fas fa-check"></i> GPS, WiFi, Bluetooth modules</li>
        <li><i class="fas fa-check"></i> Ready-made IoT project kits</li>
        <li><i class="fas fa-check"></i> Display modules and accessories</li>
      </ul>
    </div>

    <div class="about-stats">
      <div class="about-stat-card">
        <i class="fas fa-box"></i>
        <h3>500+</h3>
        <p>Products Available</p>
      </div>
      <div class="about-stat-card">
        <i class="fas fa-users"></i>
        <h3>1000+</h3>
        <p>Happy Customers</p>
      </div>
      <div class="about-stat-card">
        <i class="fas fa-map-marker-alt"></i>
        <h3>77</h3>
        <p>Districts Covered</p>
      </div>
      <div class="about-stat-card">
        <i class="fas fa-star"></i>
        <h3>4.8/5</h3>
        <p>Customer Rating</p>
      </div>
    </div>
  </div>
</div>

<%@ include file="footer.jsp" %>
</body>
</html>