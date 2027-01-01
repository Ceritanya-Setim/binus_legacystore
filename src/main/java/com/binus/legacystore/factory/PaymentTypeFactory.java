package com.binus.legacystore.factory;

import java.util.ArrayList;
import java.util.List;

import com.binus.legacystore.contracts.PaymentType;
import com.binus.legacystore.implement.BankTransferPayment;
import com.binus.legacystore.implement.CashPayment;
import com.binus.legacystore.implement.CreditCardPayment;
import com.binus.legacystore.implement.EWalletPayment;

public class PaymentTypeFactory {
  private static List<PaymentType> paymentTypes = new ArrayList<>(List.of(
      new CashPayment(),
      new CreditCardPayment(),
      new BankTransferPayment(),
      new EWalletPayment()));

  public static PaymentType getPaymentType(String type) {
    for (PaymentType paymentType : paymentTypes) {
      if (paymentType.getName().equalsIgnoreCase(type))
        return paymentType;
    }

    throw new IllegalArgumentException("No payment type not valid for type: " + type);
  }
}
