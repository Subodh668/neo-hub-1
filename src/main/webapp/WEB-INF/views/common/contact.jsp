<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"/>
  <title>Contact Us — NEO-HUB</title>
  <%@ include file="import.jsp" %>
</head>
<body>
<%@ include file="navbar.jsp" %>

<div class="page-header">
  <div class="container">
    <h1><i class="fas fa-envelope"></i> Contact Us</h1>
    <p>We'd love to hear from you!</p>
  </div>
</div>

<div class="container mt-4">
  <div class="contact-grid">

    <div class="contact-info">
      <h2>Get In Touch</h2>
      <p>Have questions about our products? Need technical help?
         We're here for you!</p>

      <div class="contact-item">
        <i class="fas fa-map-marker-alt"></i>
        <div>
          <h4>Address</h4>
          <p>Kathmandu, Bagmati Province, Nepal</p>
        </div>
      </div>
      <div class="contact-item">
        <i class="fas fa-phone"></i>
        <div>
          <h4>Phone</h4>
          <p>+977-9800000000</p>
        </div>
      </div>
      <div class="contact-item">
        <i class="fas fa-envelope"></i>
        <div>
          <h4>Email</h4>
          <p>support@neohub.com</p>
        </div>
      </div>
      <div class="contact-item">
        <i class="fas fa-clock"></i>
        <div>
          <h4>Business Hours</h4>
          <p>Sunday – Friday: 9:00 AM – 6:00 PM</p>
        </div>
      </div>
    </div>

    <div class="contact-form-card">
      <h2>Send a Message</h2>
      <c:if test="${not empty success}">
        <div class="alert alert-success">${success}</div>
      </c:if>
      <form action="${pageContext.request.contextPath}/contact" method="post">
        <div class="form-row">
          <div class="form-group">
            <label>Your Name</label>
            <input type="text" name="name" required placeholder="Full name"/>
          </div>
          <div class="form-group">
            <label>Email Address</label>
            <input type="email" name="email" required
                   placeholder="you@example.com"/>
          </div>
        </div>
        <div class="form-group">
          <label>Subject</label>
          <input type="text" name="subject" required
                 placeholder="How can we help?"/>
        </div>
        <div class="form-group">
          <label>Message</label>
          <textarea name="message" rows="5" required
                    placeholder="Describe your query..."></textarea>
        </div>
        <button type="submit" class="btn btn-primary btn-full">
          <i class="fas fa-paper-plane"></i> Send Message
        </button>
      </form>
    </div>
  </div>
</div>

<%@ include file="footer.jsp" %>
</body>
</html>