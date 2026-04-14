package com.neospark.neohub.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class PromoCode implements Serializable {

    private static final long serialVersionUID = 1L;

    private int id;
    private String code;
    private String description;
    private BigDecimal discountPercent;
    private BigDecimal maxDiscountAmount;  // cap on discount e.g. max Rs.500 off
    private BigDecimal minOrderAmount;     // minimum order to apply promo
    private int usageLimit;               // max times this code can be used
    private int usedCount;                // how many times used so far
    private LocalDate expiryDate;
    private boolean isActive;
    private LocalDateTime createdAt;

    public PromoCode() {}

    public PromoCode(int id, String code, String description,
                     BigDecimal discountPercent, BigDecimal maxDiscountAmount,
                     BigDecimal minOrderAmount, int usageLimit, int usedCount,
                     LocalDate expiryDate, boolean isActive, LocalDateTime createdAt) {
        this.id = id;
        this.code = code;
        this.description = description;
        this.discountPercent = discountPercent;
        this.maxDiscountAmount = maxDiscountAmount;
        this.minOrderAmount = minOrderAmount;
        this.usageLimit = usageLimit;
        this.usedCount = usedCount;
        this.expiryDate = expiryDate;
        this.isActive = isActive;
        this.createdAt = createdAt;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public BigDecimal getDiscountPercent() { return discountPercent; }
    public void setDiscountPercent(BigDecimal discountPercent) { this.discountPercent = discountPercent; }

    public BigDecimal getMaxDiscountAmount() { return maxDiscountAmount; }
    public void setMaxDiscountAmount(BigDecimal maxDiscountAmount) { this.maxDiscountAmount = maxDiscountAmount; }

    public BigDecimal getMinOrderAmount() { return minOrderAmount; }
    public void setMinOrderAmount(BigDecimal minOrderAmount) { this.minOrderAmount = minOrderAmount; }

    public int getUsageLimit() { return usageLimit; }
    public void setUsageLimit(int usageLimit) { this.usageLimit = usageLimit; }

    public int getUsedCount() { return usedCount; }
    public void setUsedCount(int usedCount) { this.usedCount = usedCount; }

    public LocalDate getExpiryDate() { return expiryDate; }
    public void setExpiryDate(LocalDate expiryDate) { this.expiryDate = expiryDate; }

    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    // Helper — check if promo is still valid
    public boolean isValid() {
        return isActive
                && (expiryDate == null || !LocalDate.now().isAfter(expiryDate))
                && (usageLimit == 0 || usedCount < usageLimit);
    }

    // Helper — calculate discount for a given order amount
    public BigDecimal calculateDiscount(BigDecimal orderAmount) {
        if (!isValid()) return BigDecimal.ZERO;
        if (minOrderAmount != null && orderAmount.compareTo(minOrderAmount) < 0)
            return BigDecimal.ZERO;

        BigDecimal discount = orderAmount
                .multiply(discountPercent)
                .divide(BigDecimal.valueOf(100));

        if (maxDiscountAmount != null && discount.compareTo(maxDiscountAmount) > 0)
            discount = maxDiscountAmount;

        return discount;
    }

    @Override
    public String toString() {
        return "PromoCode{id=" + id + ", code='" + code +
                "', discount=" + discountPercent + "%, isActive=" + isActive + "}";
    }
}