package com.binus.legacystore.factory;

import java.util.ArrayList;
import java.util.List;

import com.binus.legacystore.contracts.ShippingMethod;
import com.binus.legacystore.implement.ExpressShipping;
import com.binus.legacystore.implement.OvernightShipping;
import com.binus.legacystore.implement.PickupShipping;
import com.binus.legacystore.implement.RegularShipping;

public class ShippingMethodFactory {
  private static List<ShippingMethod> shippingMethods = new ArrayList<>(List.of(
      new RegularShipping(),
      new ExpressShipping(),
      new PickupShipping(),
      new OvernightShipping()));

  public static ShippingMethod getShippingMethod(String method) {
    for (ShippingMethod shippingMethod : shippingMethods) {
      if (shippingMethod.getName().equalsIgnoreCase(method))
        return shippingMethod;
    }

    throw new IllegalArgumentException("No shipping method not valid for method: " + method);
  }
}