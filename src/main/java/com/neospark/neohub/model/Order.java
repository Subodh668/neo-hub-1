package com.neospark.neohub.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class Order implements Serializable {

    private static final long serialVersionUID = 1L;

    // Order Status Constants
    public static final String STATUS_PENDING    = "PENDING";
    public static final String STATUS_CONFIRMED  = "CONFIRMED";
    public static final String STATUS_PROCESSING = "PROCESSING";
    public static final String STATUS_SHIPPED    = "SHIPPED";
    public static final String STATUS_DELIVERED  = "DELIVERED";
    public static final String STATUS_CANCELLED  = "CANCELLED";

    private int id;
    private int userId;
    private String userFullName;        // from JOIN
    private String userEmail;           // from JOIN

    // Delivery Address (snapshot at order time)
    private String deliveryProvince;
    private String deliveryDistrict;
    private String deliveryCity;
    private String deliveryWard;
    private String deliveryStreet;
    private String deliveryLandmark;
    private String deliveryPhone;

    private BigDecimal subtotal;
    private BigDecimal discountAmount;
    private BigDecimal totalAmount;
    private String promoCode;
    private int pointsUsed;
    private int pointsEarned;

    private String status;
    private String notes;

    private List<OrderItem> orderItems;
    private Payment payment;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Order() {}

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getUserFullName() { return userFullName; }
    public void setUserFullName(String userFullName) { this.userFullName = userFullName; }

    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }

    public String getDeliveryProvince() { return deliveryProvince; }
    public void setDeliveryProvince(String deliveryProvince) { this.deliveryProvince = deliveryProvince; }

    public String getDeliveryDistrict() { return deliveryDistrict; }
    public void setDeliveryDistrict(String deliveryDistrict) { this.deliveryDistrict = deliveryDistrict; }

    public String getDeliveryCity() { return deliveryCity; }
    public void setDeliveryCity(String deliveryCity) { this.deliveryCity = deliveryCity; }

    public String getDeliveryWard() { return deliveryWard; }
    public void setDeliveryWard(String deliveryWard) { this.deliveryWard = deliveryWard; }

    public String getDeliveryStreet() { return deliveryStreet; }
    public void setDeliveryStreet(String deliveryStreet) { this.deliveryStreet = deliveryStreet; }

    public String getDeliveryLandmark() { return deliveryLandmark; }
    public void setDeliveryLandmark(String deliveryLandmark) { this.deliveryLandmark = deliveryLandmark; }

    public String getDeliveryPhone() { return deliveryPhone; }
    public void setDeliveryPhone(String deliveryPhone) { this.deliveryPhone = deliveryPhone; }

    public BigDecimal getSubtotal() { return subtotal; }
    public void setSubtotal(BigDecimal subtotal) { this.subtotal = subtotal; }

    public BigDecimal getDiscountAmount() { return discountAmount; }
    public void setDiscountAmount(BigDecimal discountAmount) { this.discountAmount = discountAmount; }

    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }

    public String getPromoCode() { return promoCode; }
    public void setPromoCode(String promoCode) { this.promoCode = promoCode; }

    public int getPointsUsed() { return pointsUsed; }
    public void setPointsUsed(int pointsUsed) { this.pointsUsed = pointsUsed; }

    public int getPointsEarned() { return pointsEarned; }
    public void setPointsEarned(int pointsEarned) { this.pointsEarned = pointsEarned; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public List<OrderItem> getOrderItems() { return orderItems; }
    public void setOrderItems(List<OrderItem> orderItems) { this.orderItems = orderItems; }

    public Payment getPayment() { return payment; }
    public void setPayment(Payment payment) { this.payment = payment; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    // Helper Methods
    public String getDeliveryFullAddress() {
        StringBuilder sb = new StringBuilder();
        if (deliveryStreet != null)   sb.append(deliveryStreet).append(", ");
        if (deliveryWard != null)     sb.append("Ward ").append(deliveryWard).append(", ");
        if (deliveryCity != null)     sb.append(deliveryCity).append(", ");
        if (deliveryDistrict != null) sb.append(deliveryDistrict).append(", ");
        if (deliveryProvince != null) sb.append(deliveryProvince);
        return sb.toString();
    }

    public boolean isCancellable() {
        return STATUS_PENDING.equals(this.status) || STATUS_CONFIRMED.equals(this.status);
    }

    public boolean isPending()    { return STATUS_PENDING.equals(this.status); }
    public boolean isDelivered()  { return STATUS_DELIVERED.equals(this.status); }
    public boolean isCancelled()  { return STATUS_CANCELLED.equals(this.status); }

    @Override
    public String toString() {
        return "Order{id=" + id + ", userId=" + userId + ", total=" + totalAmount +
               ", status='" + status + "'}";
    }
}