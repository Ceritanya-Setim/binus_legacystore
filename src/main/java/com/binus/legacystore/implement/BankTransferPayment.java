package com.binus.legacystore.implement;

import java.math.BigDecimal;

import com.binus.legacystore.contracts.PaymentType;
import com.binus.legacystore.models.Customer;
import com.binus.legacystore.utils.Logger;

public class BankTransferPayment implements PaymentType {
  @Override
  public boolean processPayment(Customer customer, BigDecimal amount, Logger logger) {
    logger.log("Processing BANK_TRANSFER for " + customer.getName());
    return true;
  }

  @Override
  public String getName() {
    return "BANK_TRANSFER";
  }
}