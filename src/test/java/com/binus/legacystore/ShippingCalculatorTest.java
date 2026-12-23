package com.binus.legacystore;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.stream.Stream;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class ShippingCalculatorTest {
  private static ShippingCalculator shippingCalculator;

  @BeforeAll
  static void setup() {
    shippingCalculator = new ShippingCalculator();
  }

  private static Stream<Arguments> calculateShippingDetailedData() {
    return Stream.of(
        Arguments.of("REGULAR", 2, "Tokyo", "Tokyo", "Japan", true, true, 50000, 54500),
        Arguments.of("REGULAR", 2, "Jakarta", "Jakarta", "Indonesia", true, true, 50000, 18500),
        Arguments.of("REGULAR", 2, "Jakarta", "Surabaya", "Indonesia", true, true, 50000, 23000),
        Arguments.of("REGULAR", 2, "Jakarta", "Surabaya", "Indonesia", false, true, 50000, 15500),
        Arguments.of("REGULAR", 2, "Jakarta", "Surabaya", "Indonesia", false, false, 50000, 15000),
        Arguments.of("REGULAR", 4, "Jakarta", "Surabaya", "Indonesia", false, false, 50000, 20000),
        Arguments.of("EXPRESS", 2, "Jakarta", "Surabaya", "Indonesia", false, false, 50000, 25000),
        Arguments.of("EXPRESS", 3, "Jakarta", "Surabaya", "Indonesia", false, false, 50000, 30000),
        Arguments.of("OVERNIGHT", 2, "Jakarta", "Surabaya", "Indonesia", false, false, 50000, 50000),
        Arguments.of("OVERNIGHT", 3, "Jakarta", "Surabaya", "Indonesia", false, false, 50000, 60000),
        Arguments.of("PICKUP", 0, "Jakarta", "Surabaya", "Indonesia", false, false, 50000, 0),
        Arguments.of("PICKUP", 100, "Jakarta", "Surabaya", "Indonesia", false, false, 50000, 0),
        Arguments.of("ELSE", 3, "Jakarta", "Surabaya", "Indonesia", false, false, 50000, 15000));
  }

  @ParameterizedTest
  @MethodSource("calculateShippingDetailedData")
  void testCalculateShippingDetailed(String method, double weight, String originCity, String destCity,
      String destCountry, boolean expedited, boolean insurance, double declaredValue, double expectedBase) {
    double actualBase = shippingCalculator.calculateShippingDetailed(method, weight, originCity, destCity, destCountry,
        expedited, insurance, declaredValue);
    assertEquals(expectedBase, actualBase);
  }

  private static Stream<Arguments> estimatedDeliveryDaysData() {
    return Stream.of(
        Arguments.of("REGULAR", 5),
        Arguments.of("EXPRESS", 2),
        Arguments.of("OVERNIGHT", 1),
        Arguments.of("PICKUP", 0),
        Arguments.of("ELSE", 7));
  }

  @ParameterizedTest
  @MethodSource("estimatedDeliveryDaysData")
  void testEstimatedDeliveryDays(String method, int expectedDays) {
    int actualDays = shippingCalculator.getEstimatedDeliveryDays(method);
    assertEquals(expectedDays, actualDays);
  }

}
