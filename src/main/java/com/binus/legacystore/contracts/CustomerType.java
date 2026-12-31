package com.binus.legacystore.contracts;

import java.math.BigDecimal;

public interface CustomerType {
  BigDecimal calculateDiscount(BigDecimal subtotal);

  String getName();

  default String getBadgeForInvoice() {
    return "";
  }
}
