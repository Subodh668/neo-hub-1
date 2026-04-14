<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"/>
  <title>Promo Codes — NEO-HUB Admin</title>
  <%@ include file="../common/import.jsp" %>
</head>
<body class="admin-body">
<%@ include file="adminSidebar.jsp" %>

<div class="admin-main">
  <div class="admin-topbar">
    <h2><i class="fas fa-tag"></i> Promo Codes</h2>
    <button class="btn btn-primary" onclick="toggleModal('addModal')">
      <i class="fas fa-plus"></i> Add Promo Code
    </button>
  </div>

  <div class="admin-content">

    <c:if test="${not empty param.success}">
      <div class="alert alert-success">${param.success}</div>
    </c:if>
    <c:if test="${not empty error}">
      <div class="alert alert-danger">${error}</div>
    </c:if>

    <div class="table-card">
      <table class="admin-table">
        <thead>
          <tr>
            <th>Code</th>
            <th>Discount</th>
            <th>Min Order</th>
            <th>Max Discount</th>
            <th>Used/Limit</th>
            <th>Expiry</th>
            <th>Status</th>
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          <c:forEach var="p" items="${promoCodes}">
            <tr>
              <td><strong>${p.code}</strong></td>
              <td>${p.discountPercent}%</td>
              <td>
                <c:choose>
                  <c:when test="${p.minOrderAmount > 0}">
                    Rs. <fmt:formatNumber value="${p.minOrderAmount}" pattern="#,##0"/>
                  </c:when>
                  <c:otherwise>—</c:otherwise>
                </c:choose>
              </td>
              <td>
                <c:choose>
                  <c:when test="${not empty p.maxDiscountAmount}">
                    Rs. <fmt:formatNumber value="${p.maxDiscountAmount}" pattern="#,##0"/>
                  </c:when>
                  <c:otherwise>—</c:otherwise>
                </c:choose>
              </td>
              <td>${p.usedCount} / ${p.usageLimit == 0 ? '∞' : p.usageLimit}</td>
              <td>
                <c:choose>
                  <c:when test="${not empty p.expiryDate}">
                    <fmt:formatDate value="${p.expiryDate}" pattern="dd MMM yyyy"/>
                  </c:when>
                  <c:otherwise>No Expiry</c:otherwise>
                </c:choose>
              </td>
              <td>
                <a href="${pageContext.request.contextPath}/admin/promoCodes?action=toggle&id=${p.id}&status=${p.active}"
                   class="badge ${p.active ? 'badge-success' : 'badge-danger'}">
                  ${p.active ? 'Active' : 'Inactive'}
                </a>
              </td>
              <td>
                <a href="${pageContext.request.contextPath}/admin/promoCodes?action=delete&id=${p.id}"
                   class="btn btn-danger btn-sm"
                   onclick="return confirm('Delete this promo code?')">
                  <i class="fas fa-trash"></i>
                </a>
              </td>
            </tr>
          </c:forEach>
        </tbody>
      </table>
    </div>
  </div>
</div>

<!-- Add Promo Modal -->
<div id="addModal" class="modal" style="display:none">
  <div class="modal-content">
    <div class="modal-header">
      <h3>Add Promo Code</h3>
      <button onclick="toggleModal('addModal')" class="modal-close">
        <i class="fas fa-times"></i>
      </button>
    </div>
    <form action="${pageContext.request.contextPath}/admin/promoCodes"
          method="post">
      <input type="hidden" name="action" value="add"/>
      <div class="form-group">
        <label>Code *</label>
        <input type="text" name="code" required
               placeholder="e.g. SAVE20"
               style="text-transform:uppercase"/>
      </div>
      <div class="form-group">
        <label>Description</label>
        <input type="text" name="description"
               placeholder="Short description"/>
      </div>
      <div class="form-row">
        <div class="form-group">
          <label>Discount % *</label>
          <input type="number" name="discountPercent"
                 required step="0.01" min="1" max="100"/>
        </div>
        <div class="form-group">
          <label>Max Discount (Rs.)</label>
          <input type="number" name="maxDiscountAmount"
                 step="0.01" min="0"/>
        </div>
      </div>
      <div class="form-row">
        <div class="form-group">
          <label>Min Order (Rs.)</label>
          <input type="number" name="minOrderAmount"
                 step="0.01" min="0" value="0"/>
        </div>
        <div class="form-group">
          <label>Usage Limit (0 = unlimited)</label>
          <input type="number" name="usageLimit" value="0" min="0"/>
        </div>
      </div>
      <div class="form-group">
        <label>Expiry Date</label>
        <input type="date" name="expiryDate"/>
      </div>
      <div class="form-actions">
        <button type="submit" class="btn btn-primary">
          <i class="fas fa-save"></i> Add Promo Code
        </button>
        <button type="button" class="btn btn-outline"
                onclick="toggleModal('addModal')">
          Cancel
        </button>
      </div>
    </form>
  </div>
</div>

<script>
  function toggleModal(id) {
    const m = document.getElementById(id);
    m.style.display = m.style.display === 'none' ? 'flex' : 'none';
  }
</script>
</body>
</html>