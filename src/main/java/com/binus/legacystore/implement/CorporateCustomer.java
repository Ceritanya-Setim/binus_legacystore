package com.binus.legacystore.implement;

import java.math.BigDecimal;

import com.binus.legacystore.contracts.CustomerType;

public class CorporateCustomer implements CustomerType {
  private final BigDecimal FIRST_DISCOUNT_RATE = BigDecimal.valueOf(0.08);
  private final BigDecimal SECOND_DISCOUNT_RATE = BigDecimal.valueOf(0.15);
  private final BigDecimal LIMIT = BigDecimal.valueOf(5000000);
  private final String NAME = "CORPORATE";

  @Override
  public BigDecimal calculateDiscount(BigDecimal subtotal) {
    BigDecimal discount = subtotal.multiply(FIRST_DISCOUNT_RATE);
    if (subtotal.compareTo(LIMIT) > 1)
      discount = subtotal.multiply(SECOND_DISCOUNT_RATE);

    return discount;
  }

  @Override
  public String getName() {
    return this.NAME;
  }

  @Override
  public String getBadgeForInvoice() {
    return ">>> CORPORATE CUSTOMER <<<\n";
  }
}
