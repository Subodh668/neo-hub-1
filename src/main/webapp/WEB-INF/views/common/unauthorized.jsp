<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"/>
  <title>Unauthorized — NEO-HUB</title>
  <%@ include file="import.jsp" %>
</head>
<body>
<div class="error-page">
  <div class="error-content">
    <div class="error-code error-403">403</div>
    <h1>Access Denied</h1>
    <p>You don't have permission to access this page.</p>
    <div class="error-actions">
      <a href="${pageContext.request.contextPath}/home"
         class="btn btn-primary btn-lg">
        <i class="fas fa-home"></i> Go Home
      </a>
      <a href="${pageContext.request.contextPath}/login"
         class="btn btn-outline btn-lg">
        <i class="fas fa-sign-in-alt"></i> Login
      </a>
    </div>
  </div>
</div>
</body>
</html>