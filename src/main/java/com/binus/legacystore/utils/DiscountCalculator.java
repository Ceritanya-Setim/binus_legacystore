package com.binus.legacystore.utils;

import java.math.BigDecimal;
import java.time.Year;

import com.binus.legacystore.enums.Coupon;
import com.binus.legacystore.models.Customer;

public class DiscountCalculator {

  public BigDecimal calculateCustomerDiscount(Customer customer, BigDecimal subtotal) {
    return customer.getCustomerType().calculateDiscount(subtotal);
  }

  public BigDecimal calculateCouponDiscount(String couponCode, BigDecimal subtotal, Customer customer) {
    return calculateCouponDiscount(couponCode, subtotal, customer, Year.now());
  }

  public BigDecimal calculateCouponDiscount(String couponCode, BigDecimal subtotal, Customer customer,
      Year currentYear) {
    Coupon coupon = Coupon.fromCode(couponCode);
    if (coupon == null) {
      return BigDecimal.ZERO;
    }
    return coupon.calculateDiscount(subtotal, customer, currentYear);
  }

  public BigDecimal calculateTotalDiscount(Customer customer, BigDecimal subtotal, String couponCode) {
    return calculateCustomerDiscount(customer, subtotal)
        .add(calculateCouponDiscount(couponCode, subtotal, customer));
  }

  public boolean isCouponValid(String couponCode) {
    return Coupon.fromCode(couponCode) != null;
  }
}