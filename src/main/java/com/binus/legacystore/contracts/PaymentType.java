package com.binus.legacystore.contracts;

import java.math.BigDecimal;

import com.binus.legacystore.models.Customer;
import com.binus.legacystore.utils.Logger;

public interface PaymentType {
  boolean processPayment(Customer customer, BigDecimal amount, Logger logger);

  String getName();
}