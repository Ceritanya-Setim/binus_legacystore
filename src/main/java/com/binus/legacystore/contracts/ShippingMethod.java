package com.binus.legacystore.contracts;

import java.math.BigDecimal;

public interface ShippingMethod {
  BigDecimal calculateShipping(double weight);

  String getName();

  int getEstimatedDeliveryDays();
}
