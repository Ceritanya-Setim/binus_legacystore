package com.binus.legacystore.factory;

import java.util.ArrayList;
import java.util.List;

import com.binus.legacystore.contracts.CustomerType;
import com.binus.legacystore.implement.CorporateCustomer;
import com.binus.legacystore.implement.MemberCustomer;
import com.binus.legacystore.implement.RegularCustomer;
import com.binus.legacystore.implement.VipCustomer;

public class CustomerTypeFactory {
  private static List<CustomerType> customerTypes = new ArrayList<>(List.of(
      new RegularCustomer(),
      new MemberCustomer(),
      new CorporateCustomer(),
      new VipCustomer()));

  public static CustomerType getCustomerType(String type) {
    for (CustomerType customerType : customerTypes) {
      if (customerType.getName().equalsIgnoreCase(type))
        return customerType;
    }

    throw new IllegalArgumentException("No customer type not valid for type: " + type);
  }
}
