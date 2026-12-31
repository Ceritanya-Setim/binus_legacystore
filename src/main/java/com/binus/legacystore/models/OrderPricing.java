package com.binus.legacystore.models;

import java.math.BigDecimal;

public class OrderPricing {
  private BigDecimal discount = BigDecimal.ZERO;
  private BigDecimal shipping = BigDecimal.ZERO;
  private BigDecimal tax = BigDecimal.ZERO;
  private String couponCode;

  public BigDecimal calculateTotal(BigDecimal subtotal) {
    BigDecimal total = subtotal.subtract(this.discount).add(this.shipping).add(this.tax);
    return total.compareTo(BigDecimal.ZERO) < 0 ? BigDecimal.ZERO : total;
  }

  public void applyDiscount(BigDecimal discount, String couponCode) {
    if (discount == null || discount.compareTo(BigDecimal.ZERO) < 0) {
      throw new IllegalArgumentException("Discount amount must not be null or negative");
    }
    this.discount = discount;
    this.couponCode = normalizeCouponCode(couponCode);
  }

  private String normalizeCouponCode(String couponCode) {
    if (couponCode == null || couponCode.isBlank()) {
      return null;
    }
    return couponCode.trim();
  }

  public void setShipping(BigDecimal shipping) {
    if (shipping == null || shipping.compareTo(BigDecimal.ZERO) < 0)
      throw new IllegalArgumentException("Shipping amount must not be null or negative");

    this.shipping = shipping;
  }

  public void setTax(BigDecimal tax) {
    if (tax == null || tax.compareTo(BigDecimal.ZERO) < 0)
      throw new IllegalArgumentException("Tax amount must not be null or negative");

    this.tax = tax;
  }

  public BigDecimal getDiscount() {
    return this.discount;
  }

  public BigDecimal getShipping() {
    return this.shipping;
  }

  public BigDecimal getTax() {
    return this.tax;
  }

  public String getCouponCode() {
    return this.couponCode;
  }
}
