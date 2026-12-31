package com.binus.legacystore.implement;

import java.math.BigDecimal;

import com.binus.legacystore.contracts.PaymentType;
import com.binus.legacystore.Customer;
import com.binus.legacystore.Logger;

public class BankTransferPayment implements PaymentType {
  @Override
  public boolean processPayment(Customer customer, BigDecimal amount, Logger logger) {
    logger.log("Processing BANK_TRANSFER for " + customer.name);
    return true;
  }

  @Override
  public String getName() {
    return "BANK_TRANSFER";
  }
}
