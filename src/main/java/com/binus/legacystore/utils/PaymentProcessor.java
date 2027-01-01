package com.binus.legacystore.utils;

import java.math.BigDecimal;

import com.binus.legacystore.contracts.PaymentType;
import com.binus.legacystore.factory.PaymentTypeFactory;
import com.binus.legacystore.models.Customer;

public class PaymentProcessor {
  private final Logger logger = new Logger("[PAY]");
  private String lastTransactionId;

  public boolean processPayment(PaymentType paymentType, Customer customer, BigDecimal amount) {
    if (paymentType == null) {
      logger.log("Unknown payment type: null");
      return false;
    }
    return paymentType.processPayment(customer, amount, logger);
  }

  public boolean processPayment(String paymentType, Customer customer, BigDecimal amount) {
    PaymentType type = (paymentType == null) ? null : PaymentTypeFactory.getPaymentType(paymentType);
    if (type == null) {
      logger.log("Unknown payment type: " + paymentType);
      return false;
    }
    return type.processPayment(customer, amount, logger);
  }

  public boolean refundPayment(PaymentType paymentType, Customer customer, BigDecimal amount) {
    String typeName = (paymentType == null) ? "null" : paymentType.getName();
    logger.log("Refund requested for " + typeName + " of Rp " + amount);
    return true;
  }

  public String getLastTransactionId() {
    return lastTransactionId;
  }
}