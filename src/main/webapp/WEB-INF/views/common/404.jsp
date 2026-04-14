<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" isErrorPage="true"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"/>
  <title>404 — Page Not Found | NEO-HUB</title>
  <%@ include file="import.jsp" %>
</head>
<body>
<%@ include file="navbar.jsp" %>
<div class="error-page">
  <div class="error-content">
    <div class="error-code">404</div>
    <h1>Page Not Found</h1>
    <p>The page you're looking for doesn't exist or has been moved.</p>
    <div class="error-actions">
      <a href="${pageContext.request.contextPath}/home"
         class="btn btn-primary btn-lg">
        <i class="fas fa-home"></i> Go Home
      </a>
      <a href="${pageContext.request.contextPath}/products"
         class="btn btn-outline btn-lg">
        <i class="fas fa-shopping-bag"></i> Browse Products
      </a>
    </div>
  </div>
</div>
<%@ include file="footer.jsp" %>
</body>
</html>