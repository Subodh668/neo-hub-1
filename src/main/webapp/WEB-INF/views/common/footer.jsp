<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<footer class="footer">
  <div class="footer-container">
    <div class="footer-col">
      <h3><i class="fas fa-microchip"></i> NEO-HUB</h3>
      <p>Your one-stop shop for IoT components,
         Arduino boards, sensors and ready-made
         IoT project kits.</p>
      <div class="footer-social">
        <a href="#"><i class="fab fa-facebook"></i></a>
        <a href="#"><i class="fab fa-instagram"></i></a>
        <a href="#"><i class="fab fa-twitter"></i></a>
        <a href="#"><i class="fab fa-youtube"></i></a>
      </div>
    </div>

    <div class="footer-col">
      <h4>Quick Links</h4>
      <ul>
        <li><a href="${pageContext.request.contextPath}/home">Home</a></li>
        <li><a href="${pageContext.request.contextPath}/products">Products</a></li>
        <li><a href="${pageContext.request.contextPath}/about">About Us</a></li>
        <li><a href="${pageContext.request.contextPath}/contact">Contact</a></li>
      </ul>
    </div>

    <div class="footer-col">
      <h4>Categories</h4>
      <ul>
        <li><a href="${pageContext.request.contextPath}/products?categoryId=1">Arduino</a></li>
        <li><a href="${pageContext.request.contextPath}/products?categoryId=2">ESP32</a></li>
        <li><a href="${pageContext.request.contextPath}/products?categoryId=3">Sensors</a></li>
        <li><a href="${pageContext.request.contextPath}/products?categoryId=4">Modules</a></li>
        <li><a href="${pageContext.request.contextPath}/products?categoryId=6">IoT Kits</a></li>
      </ul>
    </div>

    <div class="footer-col">
      <h4>Contact Us</h4>
      <p><i class="fas fa-map-marker-alt"></i> Kathmandu, Nepal</p>
      <p><i class="fas fa-phone"></i> +977-9800000000</p>
      <p><i class="fas fa-envelope"></i> support@neohub.com</p>
      <p><i class="fas fa-clock"></i> Sun–Fri: 9AM – 6PM</p>
    </div>
  </div>
  <div class="footer-bottom">
    <p>&copy; 2025 NEO-HUB. All rights reserved. |
       Made with <i class="fas fa-heart text-danger"></i> in Nepal</p>
  </div>
</footer>

<script src="${pageContext.request.contextPath}/static/js/main.js"></script>