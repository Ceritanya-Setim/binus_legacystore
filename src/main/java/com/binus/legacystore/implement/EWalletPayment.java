package com.binus.legacystore.implement;

import java.math.BigDecimal;

import com.binus.legacystore.contracts.PaymentType;
import com.binus.legacystore.models.Customer;
import com.binus.legacystore.utils.Logger;

public class EWalletPayment implements PaymentType {

  private static final BigDecimal LIMIT = BigDecimal.valueOf(20_000_000);

  @Override
  public boolean processPayment(Customer customer, BigDecimal amount, Logger logger) {
    logger.log("Handling E_WALLET payment of Rp " + amount + " for " + customer.getName());
    if (amount.compareTo(LIMIT) > 0) {
      logger.log("Amount exceeds e-wallet limit");
      return false;
    }
    return true;
  }

  @Override
  public String getName() {
    return "E_WALLET";
  }
}