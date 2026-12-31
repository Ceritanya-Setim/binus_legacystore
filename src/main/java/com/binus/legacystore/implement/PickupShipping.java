package com.binus.legacystore.implement;

import java.math.BigDecimal;

import com.binus.legacystore.contracts.ShippingMethod;

public class PickupShipping implements ShippingMethod {
  private final String NAME = "PICKUP";
  private final int ESTIMATE_DELIVERY_DAYS = 0;

  @Override
  public BigDecimal calculateShipping(double weight) {
    return BigDecimal.ZERO;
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
