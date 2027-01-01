package com.binus.legacystore.implement;

import java.math.BigDecimal;

import com.binus.legacystore.contracts.PaymentType;
import com.binus.legacystore.models.Customer;
import com.binus.legacystore.utils.Logger;

public class CashPayment implements PaymentType {
  @Override
  public boolean processPayment(Customer customer, BigDecimal amount, Logger logger) {
    logger.log("Processing CASH payment of Rp " + amount);
    return true;
  }

  @Override
  public String getName() {
    return "CASH";
  }
}