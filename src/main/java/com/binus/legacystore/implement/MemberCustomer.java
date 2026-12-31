package com.binus.legacystore.implement;

import java.math.BigDecimal;

import com.binus.legacystore.contracts.CustomerType;

public class MemberCustomer implements CustomerType {
  private final BigDecimal DISCOUNT_RATE = BigDecimal.valueOf(0.05);
  private final String NAME = "MEMBER";

  @Override
  public BigDecimal calculateDiscount(BigDecimal subtotal) {
    return subtotal.multiply(DISCOUNT_RATE);
  }

  @Override
  public String getName() {
    return this.NAME;
  }

  @Override
  public String getBadgeForInvoice() {
    return ">>> MEMBER <<<\n";
  }
}
