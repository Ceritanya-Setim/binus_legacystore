package com.binus.legacystore.models;

import java.math.BigDecimal;

public class ProductPricing {
  private BigDecimal price;
  private BigDecimal discountPercent;

  public ProductPricing(BigDecimal price) {
    if (price == null || price.compareTo(BigDecimal.ZERO) < 0) {
      throw new IllegalArgumentException("Price must not be null or negative");
    }
    this.price = price;
    this.discountPercent = BigDecimal.ZERO;
  }

  public BigDecimal getPrice() {
    return this.price;
  }

  public BigDecimal getDiscountPercent() {
    return this.discountPercent;
  }
}
