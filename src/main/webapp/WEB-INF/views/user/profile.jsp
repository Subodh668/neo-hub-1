<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"/>
  <title>My Profile — NEO-HUB</title>
  <%@ include file="../common/import.jsp" %>
</head>
<body>
<%@ include file="../common/navbar.jsp" %>

<div class="page-header">
  <div class="container">
    <h1><i class="fas fa-user"></i> My Profile</h1>
  </div>
</div>

<div class="container mt-4">

  <c:if test="${not empty success}">
    <div class="alert alert-success">
      <i class="fas fa-check-circle"></i> ${success}
    </div>
  </c:if>
  <c:if test="${not empty error}">
    <div class="alert alert-danger">
      <i class="fas fa-exclamation-circle"></i> ${error}
    </div>
  </c:if>

  <div class="profile-layout">

    <!-- Sidebar -->
    <aside class="profile-sidebar">
      <div class="profile-avatar">
        <c:choose>
          <c:when test="${not empty user.profileImage}">
            <img src="${pageContext.request.contextPath}/static/uploads/profiles/${user.profileImage}"
                 alt="Profile Photo" class="avatar-img"/>
          </c:when>
          <c:otherwise>
            <div class="avatar-placeholder">
              <i class="fas fa-user"></i>
            </div>
          </c:otherwise>
        </c:choose>
        <h3>${user.fullName}</h3>
        <p>${user.email}</p>
      </div>

      <div class="points-card">
        <i class="fas fa-star"></i>
        <div>
          <strong>${points}</strong>
          <span>Reward Points</span>
        </div>
      </div>

      <!-- Upload Photo -->
      <form action="${pageContext.request.contextPath}/user/profile"
            method="post" enctype="multipart/form-data"
            class="upload-form">
        <input type="hidden" name="action" value="uploadPhoto"/>
        <label class="btn btn-outline btn-full">
          <i class="fas fa-camera"></i> Change Photo
          <input type="file" name="profilePhoto"
                 accept="image/*" style="display:none"
                 onchange="this.form.submit()"/>
        </label>
      </form>
    </aside>

    <!-- Main Content -->
    <div class="profile-content">

      <!-- Tab Navigation -->
      <div class="tab-nav">
        <button class="tab-btn active" onclick="showTab('profileTab', this)">
          <i class="fas fa-user"></i> Profile Info
        </button>
        <button class="tab-btn" onclick="showTab('passwordTab', this)">
          <i class="fas fa-lock"></i> Change Password
        </button>
      </div>

      <!-- Profile Info Tab -->
      <div id="profileTab" class="tab-content active">
        <div class="card">
          <h3>Personal Information</h3>
          <form action="${pageContext.request.contextPath}/user/profile"
                method="post">
            <input type="hidden" name="action" value="updateProfile"/>

            <div class="form-row">
              <div class="form-group">
                <label>Full Name</label>
                <input type="text" name="fullName"
                       value="${user.fullName}" required/>
              </div>
              <div class="form-group">
                <label>Phone Number</label>
                <input type="text" name="phone"
                       value="${user.phone}"/>
              </div>
            </div>

            <h4 class="mt-3">Address</h4>
            <div class="form-row">
              <div class="form-group">
                <label>Province</label>
                <input type="text" name="province"
                       value="${user.province}"/>
              </div>
              <div class="form-group">
                <label>District</label>
                <input type="text" name="district"
                       value="${user.district}"/>
              </div>
            </div>

            <div class="form-row">
              <div class="form-group">
                <label>City / Municipality</label>
                <input type="text" name="city"
                       value="${user.city}"/>
              </div>
              <div class="form-group">
                <label>Ward No.</label>
                <input type="text" name="ward"
                       value="${user.ward}"/>
              </div>
            </div>

            <div class="form-row">
              <div class="form-group">
                <label>Street</label>
                <input type="text" name="street"
                       value="${user.street}"/>
              </div>
              <div class="form-group">
                <label>Landmark</label>
                <input type="text" name="landmark"
                       value="${user.landmark}"/>
              </div>
            </div>

            <button type="submit" class="btn btn-primary">
              <i class="fas fa-save"></i> Save Changes
            </button>
          </form>
        </div>
      </div>

      <!-- Password Tab -->
      <div id="passwordTab" class="tab-content">
        <div class="card">
          <h3>Change Password</h3>
          <form action="${pageContext.request.contextPath}/user/profile"
                method="post">
            <input type="hidden" name="action" value="changePassword"/>
            <div class="form-group">
              <label>Current Password</label>
              <input type="password" name="currentPassword" required/>
            </div>
            <div class="form-group">
              <label>New Password</label>
              <input type="password" name="newPassword"
                     required minlength="6"/>
            </div>
            <div class="form-group">
              <label>Confirm New Password</label>
              <input type="password" name="confirmPassword"
                     required minlength="6"/>
            </div>
            <button type="submit" class="btn btn-primary">
              <i class="fas fa-key"></i> Update Password
            </button>
          </form>
        </div>
      </div>

    </div>
  </div>
</div>

<%@ include file="../common/footer.jsp" %>
<script>
  function showTab(tabId, btn) {
    document.querySelectorAll('.tab-content').forEach(t =>
      t.classList.remove('active'));
    document.querySelectorAll('.tab-btn').forEach(b =>
      b.classList.remove('active'));
    document.getElementById(tabId).classList.add('active');
    btn.classList.add('active');
  }
</script>
</body>
</html>