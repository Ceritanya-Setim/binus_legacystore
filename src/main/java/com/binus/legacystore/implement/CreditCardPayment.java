package com.binus.legacystore.implement;

import java.math.BigDecimal;

import com.binus.legacystore.contracts.PaymentType;
import com.binus.legacystore.models.Customer;
import com.binus.legacystore.utils.Logger;

public class CreditCardPayment implements PaymentType {

  private static final BigDecimal LIMIT = BigDecimal.valueOf(100_000_000);

  @Override
  public boolean processPayment(Customer customer, BigDecimal amount, Logger logger) {
    logger.log("Processing CREDIT_CARD payment for " + customer.getName() + " of Rp " + amount);
    if (amount.compareTo(LIMIT) > 0) {
      logger.log("Amount exceeds credit card limit");
      return false;
    }
    return true;
  }

  @Override
  public String getName() {
    return "CREDIT_CARD";
  }
}