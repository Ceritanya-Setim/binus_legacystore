package com.binus.legacystore;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.stream.Stream;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class PaymentProcessorTest {
  private static PaymentProcessor paymentProcessor;

  @BeforeAll
  static void setuo() {
    paymentProcessor = new PaymentProcessor();
  }

  private static Stream<Arguments> processPaymentData() {
    Customer customer = new Customer(1, "Alice Wijaya", "alice@example.com", 2);
    return Stream.of(
        Arguments.of("CASH", customer, 100000000, true),
        Arguments.of("CREDIT_CARD", customer, 100000000, true),
        Arguments.of("CREDIT_CARD", customer, 200000000, false),
        Arguments.of("BANK_TRANSFER", customer, 100000000, true),
        Arguments.of("E_WALLET", customer, 20000000, true),
        Arguments.of("E_WALLET", customer, 30000000, false),
        Arguments.of("UNKNOWN", customer, 300000000, false));
  }

  @ParameterizedTest
  @MethodSource("processPaymentData")
  void testProcessPayment(String paymentType, Customer customer, double amount, boolean expectedResult) {
    boolean actualResult = paymentProcessor.processPayment(paymentType, customer, amount);
    assertEquals(expectedResult, actualResult);
  }
}
