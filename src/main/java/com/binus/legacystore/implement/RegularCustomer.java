package com.binus.legacystore.implement;

import java.math.BigDecimal;

import com.binus.legacystore.contracts.CustomerType;

public class RegularCustomer implements CustomerType {
  private final String NAME = "REGULAR";

  @Override
  public BigDecimal calculateDiscount(BigDecimal subtotal) {
    return BigDecimal.ZERO;
  }

  @Override
  public String getName() {
    return this.NAME;
  }
}
