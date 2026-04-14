package com.neospark.neohub.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Payment implements Serializable {

    private static final long serialVersionUID = 1L;

    // Payment Method Constants
    public static final String METHOD_COD    = "CASH_ON_DELIVERY";
    public static final String METHOD_KHALTI = "KHALTI";

    // Payment Status Constants
    public static final String STATUS_PENDING   = "PENDING";
    public static final String STATUS_COMPLETED = "COMPLETED";
    public static final String STATUS_FAILED    = "FAILED";
    public static final String STATUS_REFUNDED  = "REFUNDED";

    private int id;
    private int orderId;
    private String paymentMethod;
    private String transactionId;   // Khalti transaction ID
    private String pidx;            // Khalti pidx token
    private BigDecimal amount;
    private String status;
    private LocalDateTime paidAt;
    private LocalDateTime createdAt;

    public Payment() {}

    public Payment(int id, int orderId, String paymentMethod, String transactionId,
                   String pidx, BigDecimal amount, String status,
                   LocalDateTime paidAt, LocalDateTime createdAt) {
        this.id = id;
        this.orderId = orderId;
        this.paymentMethod = paymentMethod;
        this.transactionId = transactionId;
        this.pidx = pidx;
        this.amount = amount;
        this.status = status;
        this.paidAt = paidAt;
        this.createdAt = createdAt;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getOrderId() { return orderId; }
    public void setOrderId(int orderId) { this.orderId = orderId; }

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }

    public String getPidx() { return pidx; }
    public void setPidx(String pidx) { this.pidx = pidx; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getPaidAt() { return paidAt; }
    public void setPaidAt(LocalDateTime paidAt) { this.paidAt = paidAt; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    // Helpers
    public boolean isKhalti() { return METHOD_KHALTI.equals(this.paymentMethod); }
    public boolean isCOD()    { return METHOD_COD.equals(this.paymentMethod); }
    public boolean isCompleted() { return STATUS_COMPLETED.equals(this.status); }

    @Override
    public String toString() {
        return "Payment{id=" + id + ", orderId=" + orderId +
                ", method='" + paymentMethod + "', status='" + status + "'}";
    }
}