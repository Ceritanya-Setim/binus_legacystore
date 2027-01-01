package com.binus.legacystore.enums;

import java.math.BigDecimal;
import java.time.Year;

import com.binus.legacystore.models.Customer;

public enum Coupon {
  DISKON10(new BigDecimal("0.10")),
  DISKON20(new BigDecimal("0.20")),
  FREESHIP(BigDecimal.ZERO),
  NEWUSER(new BigDecimal("0.15")) {
    @Override
    public boolean isEligible(Customer customer, Year currentYear) {
      return customer != null && currentYear.equals(customer.getAccountStats().getYearJoined());
    }
  },
  VIPONLY(new BigDecimal("0.25")) {
    @Override
    public boolean isEligible(Customer customer, Year currentYear) {
      return hasCustomerType(customer, "VIP");
    }
  },
  CORPORATE5(new BigDecimal("0.05")) {
    @Override
    public boolean isEligible(Customer customer, Year currentYear) {
      return hasCustomerType(customer, "CORPORATE");
    }
  };

  private final BigDecimal rate;

  Coupon(BigDecimal rate) {
    this.rate = rate;
  }

  public boolean isEligible(Customer customer, Year currentYear) {
    return true;
  }

  public BigDecimal calculateDiscount(BigDecimal subtotal, Customer customer, Year currentYear) {
    if (!isEligible(customer, currentYear)) {
      return BigDecimal.ZERO;
    }
    return subtotal.multiply(rate);
  }

  public static Coupon fromCode(String code) {
    if (code == null || code.isEmpty()) {
      return null;
    }
    try {
      return Coupon.valueOf(code);
    } catch (IllegalArgumentException e) {
      return null;
    }
  }

  private static boolean hasCustomerType(Customer customer, String expectedName) {
    return customer != null
        && customer.getCustomerType() != null
        && expectedName.equalsIgnoreCase(customer.getCustomerType().getName());
  }
}