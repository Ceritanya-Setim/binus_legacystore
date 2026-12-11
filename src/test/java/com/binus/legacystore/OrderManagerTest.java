package com.binus.legacystore;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class OrderManagerTest {
  private static OrderManager orderManager;

  @BeforeAll
  static void setup() {
    orderManager = new OrderManager();
    // Sesuai kondisi sebelum OrderManager di panggil di Main.java
    Customer alice = new Customer(1, "Alice Wijaya", "alice@example.com", 2);
    alice.phoneNumber = "0812-3456-7890";
    alice.street = "Jl. Sudirman No. 1";
    alice.city = "Jakarta";
    alice.postalCode = "10220";
    alice.country = "Indonesia";
    orderManager.addCustomer(alice);

    Customer bob = new Customer(2, "Bob Santoso", "bob@example.com", 3);
    bob.phoneNumber = "0813-1111-2222";
    bob.street = "Jl. Thamrin No. 5";
    bob.city = "Jakarta";
    bob.postalCode = "10310";
    bob.country = "Indonesia";
    orderManager.addCustomer(bob);

    Customer corp = new Customer(3, "PT Maju Jaya", "purchasing@majujaya.co.id", 4);
    corp.phoneNumber = "021-555-0000";
    corp.street = "Jl. HR Rasuna Said Kav. 22";
    corp.city = "Jakarta";
    corp.postalCode = "12950";
    corp.country = "Indonesia";
    corp.taxId = "01.234.567.8-901.000";
    corp.contactPerson = "Pak Budi";
    orderManager.addCustomer(corp);

    Customer reguler = new Customer(4, "Citra Dewi", "citra@example.com", 1);
    reguler.phoneNumber = "0856-7777-8888";
    reguler.street = "Jl. Margonda Raya No. 100";
    reguler.city = "Depok";
    reguler.postalCode = "16424";
    reguler.country = "Indonesia";
    orderManager.addCustomer(reguler);

    orderManager.addProduct(new Product(101, "Laptop Gaming X1", 18500000, 1, 2.5, 10));
    orderManager.addProduct(new Product(102, "Wireless Mouse", 350000, 1, 0.2, 50));
    orderManager.addProduct(new Product(103, "Mechanical Keyboard", 1200000, 1, 1.1, 20));
    orderManager.addProduct(new Product(201, "Clean Code (Book)", 450000, 2, 0.6, 30));
    orderManager.addProduct(new Product(202, "Refactoring (Book)", 550000, 2, 0.7, 25));
    orderManager.addProduct(new Product(301, "T-Shirt Polos", 150000, 3, 0.3, 100));
    orderManager.addProduct(new Product(401, "Kopi Arabika 200g", 95000, 4, 0.2, 80));
  }

  private static Stream<Arguments> createOrderData() {
    // Order
    List<OrderItem> aliceItem = new ArrayList<>();
    aliceItem.add(createOrderItem(101, "Laptop Gaming X1", 1, 18500000.00, 18500000.00));
    aliceItem.add(createOrderItem(102, "Wireless Mouse", 2, 350000.00, 700000.00));
    Order aliceOrder = createOrder(1001, 1, "PAID", "CREDIT_CARD", "REGULAR", null, false, null, 19200000.00, 960000.00,
        15000.00, 2006400.00, 20261400.00, aliceItem);

    List<OrderItem> bobItem = new ArrayList<>();
    bobItem.add(createOrderItem(103, "Mechanical Keyboard", 2, 1200000.00, 2400000.00));
    bobItem.add(createOrderItem(201, "Clean Code (Book)", 1, 450000.00, 450000.00));
    Order bobOrder = createOrder(1002, 2, "PAID", "E_WALLET", "EXPRESS", "DISKON10", false, null, 2850000.00,
        712500.00,
        28000.00, 235125.00, 2400625.00, bobItem);

    List<OrderItem> corpItem = new ArrayList<>();
    corpItem.add(createOrderItem(201, "Clean Code (Book)", 10, 450000.00, 4500000.00));
    corpItem.add(createOrderItem(202, "Refactoring (Book)", 10, 550000.00, 5500000.00));
    Order corpOrder = createOrder(1003, 3, "PAID", "BANK_TRANSFER", "OVERNIGHT", null, false, null, 10000000.00,
        1200000.00,
        260000.00, 968000.00, 10028000.00, corpItem);

    List<OrderItem> citraItem = new ArrayList<>();
    citraItem.add(createOrderItem(301, "T-Shirt Polos", 1, 150000.00, 150000.00));
    citraItem.add(createOrderItem(401, "Kopi Arabika 200g", 2, 95000.00, 190000.00));
    Order citraOrder = createOrder(1004, 4, "PAID", "CASH", "PICKUP", null, true, "Happy birthday!", 340000.00,
        0.00,
        0.00, 37400.00, 377400.00, citraItem);

    return Stream.of(
        Arguments.of(1, setCart(101, 1, 102, 2), "CREDIT_CARD", "REGULAR", null, false, null, aliceOrder),
        Arguments.of(2, setCart(103, 2, 201, 1), "E_WALLET", "EXPRESS", "DISKON10", false, null, bobOrder),
        Arguments.of(3, setCart(201, 10, 202, 10), "BANK_TRANSFER", "OVERNIGHT", null, false, null, corpOrder),
        Arguments.of(4, setCart(301, 1, 401, 2), "CASH", "PICKUP", null, true, "Happy birthday!", citraOrder));
  }

  @ParameterizedTest
  @MethodSource("createOrderData")
  void testCreateOrder(int customerId,
      Map<Integer, Integer> productQuantities,
      String paymentType,
      String shippingMethod,
      String couponCode,
      boolean isGift,
      String giftMessage, Order expectedOrder) {
    Order actualOrder = orderManager.createOrder(customerId, productQuantities, paymentType, shippingMethod, couponCode,
        isGift, giftMessage);
    assertEquals(expectedOrder.orderId, actualOrder.orderId);
    assertEquals(expectedOrder.customerId, actualOrder.customerId);

    int index = 0;
    for (OrderItem orderItemActual : actualOrder.items) {
      assertEquals(expectedOrder.items.get(index).productId, orderItemActual.productId);
      assertEquals(expectedOrder.items.get(index).productName, orderItemActual.productName);
      assertEquals(expectedOrder.items.get(index).quantity, orderItemActual.quantity);
      assertEquals(expectedOrder.items.get(index).unitPrice, orderItemActual.unitPrice);
      assertEquals(expectedOrder.items.get(index).subtotal, orderItemActual.subtotal);
      index++;
    }

    assertEquals(expectedOrder.subtotal, actualOrder.subtotal, 0.001);
    assertEquals(expectedOrder.discount, actualOrder.discount, 0.001);
    assertEquals(expectedOrder.shipping, actualOrder.shipping, 0.001);
    assertEquals(expectedOrder.tax, actualOrder.tax, 0.001);
    assertEquals(expectedOrder.total, actualOrder.total, 0.001);
    assertEquals(expectedOrder.status, actualOrder.status);
    assertEquals(expectedOrder.paymentType, actualOrder.paymentType);
    assertEquals(expectedOrder.shippingMethod, actualOrder.shippingMethod);
    assertEquals(expectedOrder.couponCode, actualOrder.couponCode);
    assertEquals(expectedOrder.isGift, actualOrder.isGift);
    assertEquals(expectedOrder.giftMessage, actualOrder.giftMessage);
  }

  private static Stream<Arguments> cancelOrderData() {
    return Stream.of(
        Arguments.of("PAID", true, "CANCELLED"),
        Arguments.of("SHIPPED", false, "SHIPPED"),
        Arguments.of("DELIVERED", false, "DELIVERED"));
  }

  @ParameterizedTest
  @MethodSource("cancelOrderData")
  void testCancelOrder(String initialStatus, boolean expectedResult, String expectedFinalStatus) {
    Customer customer = orderManager.findCustomer(1);
    int stock101Before = orderManager.findProduct(101).stockQuantity;
    int stock102Before = orderManager.findProduct(102).stockQuantity;
    double spentBefore = customer.totalSpent;
    Order created = orderManager.createOrder(1, setCart(101, 1, 102, 2), "CREDIT_CARD", "REGULAR", null, false, null);
    created.status = initialStatus;
    boolean actualResult = orderManager.cancelOrder(created.orderId);
    assertEquals(expectedResult, actualResult);
    assertEquals(expectedFinalStatus, created.status);

    if (expectedResult) {
      // Stok & totalSpent kembali ke kondisi sebelum order dibuat
      assertEquals(stock101Before, orderManager.findProduct(101).stockQuantity);
      assertEquals(stock102Before, orderManager.findProduct(102).stockQuantity);
      assertEquals(spentBefore, customer.totalSpent, 0.001);
    } else {
      // Stok tetap berkurang & totalSpent tetap bertambah
      assertEquals(stock101Before - 1, orderManager.findProduct(101).stockQuantity);
      assertEquals(stock102Before - 2, orderManager.findProduct(102).stockQuantity);
      assertEquals(spentBefore + created.total, customer.totalSpent, 0.001);
    }
  }

  private static Stream<Arguments> shipOrderData() {
    return Stream.of(
        Arguments.of("PAID", true, "SHIPPED"),
        Arguments.of("NOT-PAID", false, "NOT-PAID"));
  }

  @ParameterizedTest
  @MethodSource("shipOrderData")
  void testShipOrder(String initialStatus, boolean expectedResult, String expectedFinalStatus) {
    Order created = orderManager.createOrder(1, setCart(101, 1, 102, 2), "CREDIT_CARD", "REGULAR", null, false, null);
    created.status = initialStatus;
    boolean actualResult = orderManager.shipOrder(created.orderId, "JNE123456785678567856785678");
    assertEquals(expectedResult, actualResult);
    assertEquals(expectedFinalStatus, created.status);
  }

  private static Map<Integer, Integer> setCart(int k1, int v1, int k2, int v2) {
    Map<Integer, Integer> cart = new LinkedHashMap<>();
    cart.put(k1, v1);
    cart.put(k2, v2);
    return cart;
  }

  private static Order createOrder(int orderId, int customerId, String status,
      String paymentType, String shippingMethod, String couponCode, boolean isGift, String giftMessage, double subtotal,
      double discount,
      double shipping, double tax, double total, List<OrderItem> items) {

    Order order = new Order();
    order.orderId = orderId;
    order.customerId = customerId;
    order.status = status;
    order.paymentType = paymentType;
    order.shippingMethod = shippingMethod;
    order.couponCode = couponCode;
    order.isGift = isGift;
    order.giftMessage = giftMessage;
    order.subtotal = subtotal;
    order.discount = discount;
    order.shipping = shipping;
    order.tax = tax;
    order.total = total;
    order.items = items;

    return order;
  }

  private static OrderItem createOrderItem(int productId, String productName, int quantity, double unitPrice,
      double subtotal) {
    OrderItem orderItem = new OrderItem();
    orderItem.productId = productId;
    orderItem.productName = productName;
    orderItem.quantity = quantity;
    orderItem.unitPrice = unitPrice;
    orderItem.subtotal = subtotal;

    return orderItem;
  }
}
