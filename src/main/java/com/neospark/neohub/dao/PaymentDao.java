package com.neospark.neohub.dao;

import com.neospark.neohub.model.Payment;

public interface PaymentDao {
    boolean createPayment(Payment payment);
    Payment getPaymentByOrderId(int orderId);
    Payment getPaymentByTransactionId(String transactionId);
    Payment getPaymentByPidx(String pidx);
    boolean updatePaymentStatus(int paymentId, String status, String transactionId);
}