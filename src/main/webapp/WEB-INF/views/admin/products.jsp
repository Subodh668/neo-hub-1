<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"/>
  <title>Products — NEO-HUB Admin</title>
  <%@ include file="../common/import.jsp" %>
</head>
<body class="admin-body">
<%@ include file="adminSidebar.jsp" %>

<div class="admin-main">
  <div class="admin-topbar">
    <h2><i class="fas fa-box"></i> Products</h2>
    <a href="${pageContext.request.contextPath}/admin/products?action=add"
       class="btn btn-primary">
      <i class="fas fa-plus"></i> Add Product
    </a>
  </div>

  <div class="admin-content">

    <c:if test="${not empty param.success}">
      <div class="alert alert-success">${param.success}</div>
    </c:if>

    <div class="table-card">
      <table class="admin-table">
        <thead>
          <tr>
            <th>#</th>
            <th>Image</th>
            <th>Name</th>
            <th>Category</th>
            <th>Price</th>
            <th>Stock</th>
            <th>Status</th>
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          <c:forEach var="p" items="${products}" varStatus="s">
            <tr>
              <td>${s.count}</td>
              <td>
                <c:choose>
                  <c:when test="${not empty p.image}">
                    <img src="${pageContext.request.contextPath}/static/uploads/products/${p.image}"
                         class="table-img" alt="${p.name}"/>
                  </c:when>
                  <c:otherwise>
                    <div class="table-img-placeholder">
                      <i class="fas fa-microchip"></i>
                    </div>
                  </c:otherwise>
                </c:choose>
              </td>
              <td>${p.name}</td>
              <td>${p.categoryName}</td>
              <td>Rs. <fmt:formatNumber value="${p.price}" pattern="#,##0.00"/></td>
              <td>
                <c:choose>
                  <c:when test="${p.stock == 0}">
                    <span class="badge badge-danger">${p.stock}</span>
                  </c:when>
                  <c:when test="${p.stock <= 5}">
                    <span class="badge badge-warning">${p.stock}</span>
                  </c:when>
                  <c:otherwise>
                    <span class="badge badge-success">${p.stock}</span>
                  </c:otherwise>
                </c:choose>
              </td>
              <td>
                <a href="${pageContext.request.contextPath}/admin/products?action=toggle&id=${p.id}&status=${p.active}"
                   class="badge ${p.active ? 'badge-success' : 'badge-danger'}">
                  ${p.active ? 'Active' : 'Inactive'}
                </a>
              </td>
              <td>
                <div class="action-btns">
                  <a href="${pageContext.request.contextPath}/admin/products?action=edit&id=${p.id}"
                     class="btn btn-outline btn-sm">
                    <i class="fas fa-edit"></i>
                  </a>
                  <a href="${pageContext.request.contextPath}/admin/products?action=delete&id=${p.id}"
                     class="btn btn-danger btn-sm"
                     onclick="return confirm('Delete this product?')">
                    <i class="fas fa-trash"></i>
                  </a>
                </div>
              </td>
            </tr>
          </c:forEach>
        </tbody>
      </table>
    </div>
  </div>
</div>
</body>
</html>