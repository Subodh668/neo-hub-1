package com.neospark.neohub.model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class UserPoints implements Serializable {

    private static final long serialVersionUID = 1L;

    // Transaction Type Constants
    public static final String TYPE_EARNED  = "EARNED";
    public static final String TYPE_USED    = "USED";
    public static final String TYPE_EXPIRED = "EXPIRED";

    private int id;
    private int userId;
    private int totalPoints;         // current balance
    private int transactionPoints;   // points in this transaction
    private String transactionType;  // EARNED / USED / EXPIRED
    private String description;      // e.g. "Earned from Order #45"
    private int orderId;             // which order triggered this
    private LocalDateTime createdAt;

    public UserPoints() {}

    public UserPoints(int id, int userId, int totalPoints, int transactionPoints,
                      String transactionType, String description,
                      int orderId, LocalDateTime createdAt) {
        this.id = id;
        this.userId = userId;
        this.totalPoints = totalPoints;
        this.transactionPoints = transactionPoints;
        this.transactionType = transactionType;
        this.description = description;
        this.orderId = orderId;
        this.createdAt = createdAt;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public int getTotalPoints() { return totalPoints; }
    public void setTotalPoints(int totalPoints) { this.totalPoints = totalPoints; }

    public int getTransactionPoints() { return transactionPoints; }
    public void setTransactionPoints(int transactionPoints) { this.transactionPoints = transactionPoints; }

    public String getTransactionType() { return transactionType; }
    public void setTransactionType(String transactionType) { this.transactionType = transactionType; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getOrderId() { return orderId; }
    public void setOrderId(int orderId) { this.orderId = orderId; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public boolean isEarned()  { return TYPE_EARNED.equals(this.transactionType); }
    public boolean isUsed()    { return TYPE_USED.equals(this.transactionType); }

    @Override
    public String toString() {
        return "UserPoints{userId=" + userId + ", totalPoints=" + totalPoints +
               ", type='" + transactionType + "', points=" + transactionPoints + "}";
    }
}