package com.binus.legacystore.implement;

import java.math.BigDecimal;

import com.binus.legacystore.contracts.ShippingMethod;

public class OvernightShipping implements ShippingMethod {
  private final BigDecimal PRICE_PER_WEIGHT = BigDecimal.valueOf(10000);
  private final BigDecimal MINIMUM_PRICE = BigDecimal.valueOf(50000);
  private final String NAME = "OVERNIGHT";
  private final int ESTIMATE_DELIVERY_DAYS = 1;

  @Override
  public BigDecimal calculateShipping(double weight) {
    BigDecimal shipping = BigDecimal.valueOf(weight).multiply(PRICE_PER_WEIGHT);
    if (shipping.compareTo(MINIMUM_PRICE) < 0) {
      shipping = MINIMUM_PRICE;
    }

    return shipping;
  }

  @Override
  public String getName() {
    return this.NAME;
  }

  @Override
  public int getEstimatedDeliveryDays() {
    return ESTIMATE_DELIVERY_DAYS;
  }
}
