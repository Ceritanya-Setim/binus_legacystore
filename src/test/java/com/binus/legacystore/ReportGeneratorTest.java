package com.binus.legacystore;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.HashMap;
import java.util.stream.Stream;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class ReportGeneratorTest {
  private static ReportGenerator reportGenerator;
  private static OrderManager manager;

  @BeforeAll
  static void setup() {
    reportGenerator = new ReportGenerator();
    manager = new OrderManager();

    Customer alice = new Customer(1, "Alice Wijaya", "alice@example.com", 2);
    alice.phoneNumber = "0812-3456-7890";
    alice.street = "Jl. Sudirman No. 1";
    alice.city = "Jakarta";
    alice.postalCode = "10220";
    alice.country = "Indonesia";
    manager.addCustomer(alice);

    Customer bob = new Customer(2, "Bob Santoso", "bob@example.com", 3);
    bob.phoneNumber = "0813-1111-2222";
    bob.street = "Jl. Thamrin No. 5";
    bob.city = "Jakarta";
    bob.postalCode = "10310";
    bob.country = "Indonesia";
    manager.addCustomer(bob);

    Customer corp = new Customer(3, "PT Maju Jaya", "purchasing@majujaya.co.id", 4);
    corp.phoneNumber = "021-555-0000";
    corp.street = "Jl. HR Rasuna Said Kav. 22";
    corp.city = "Jakarta";
    corp.postalCode = "12950";
    corp.country = "Indonesia";
    corp.taxId = "01.234.567.8-901.000";
    corp.contactPerson = "Pak Budi";
    manager.addCustomer(corp);

    Customer reguler = new Customer(4, "Citra Dewi", "citra@example.com", 1);
    reguler.phoneNumber = "0856-7777-8888";
    reguler.street = "Jl. Margonda Raya No. 100";
    reguler.city = "Depok";
    reguler.postalCode = "16424";
    reguler.country = "Indonesia";
    manager.addCustomer(reguler);

    manager.addProduct(new Product(101, "Laptop Gaming X1", 18500000, 1, 2.5, 10));
    manager.addProduct(new Product(102, "Wireless Mouse", 350000, 1, 0.2, 50));
    manager.addProduct(new Product(103, "Mechanical Keyboard", 1200000, 1, 1.1, 20));
    manager.addProduct(new Product(201, "Clean Code (Book)", 450000, 2, 0.6, 30));
    manager.addProduct(new Product(202, "Refactoring (Book)", 550000, 2, 0.7, 25));
    manager.addProduct(new Product(301, "T-Shirt Polos", 150000, 3, 0.3, 100));
    manager.addProduct(new Product(401, "Kopi Arabika 200g", 95000, 4, 0.2, 80));

    Map<Integer, Integer> aliceCart = new HashMap<>();
    aliceCart.put(101, 1);
    aliceCart.put(102, 2);
    manager.createOrder(
        1, aliceCart, "CREDIT_CARD", "REGULAR", null, false, null);

    Map<Integer, Integer> bobCart = new HashMap<>();
    bobCart.put(103, 2);
    bobCart.put(201, 1);
    manager.createOrder(
        2, bobCart, "E_WALLET", "EXPRESS", "DISKON10", false, null);

    Map<Integer, Integer> corpCart = new HashMap<>();
    corpCart.put(201, 10);
    corpCart.put(202, 10);
    manager.createOrder(
        3, corpCart, "BANK_TRANSFER", "OVERNIGHT", null, false, null);

    Map<Integer, Integer> citraCart = new HashMap<>();
    citraCart.put(301, 1);
    citraCart.put(401, 2);
    manager.createOrder(
        4, citraCart, "CASH", "PICKUP", null, true, "Happy birthday!");
  }

  private static Stream<Arguments> generateCustomerReportData() {
    StringBuilder sb = new StringBuilder();
    sb.append("====================================================\n");
    sb.append("            CUSTOMER REPORT                         \n");
    sb.append("====================================================\n");
    sb.append("Generated: ").append(new java.util.Date()).append("\n\n");
    sb.append("Total Customers: 4\n");
    sb.append("Active Customers: 4\n");
    sb.append("  Regular: 1\n");
    sb.append("  Member: 1\n");
    sb.append("  VIP: 1\n");
    sb.append("  Corporate: 1\n\n");
    sb.append("Customer List:\n");
    sb.append("----------------------------------------------------\n");
    sb.append("1 - Alice Wijaya (MEMBER) - Spent: Rp 2.02614E7\n");
    sb.append("2 - Bob Santoso (VIP) - Spent: Rp 2400625.0\n");
    sb.append("3 - PT Maju Jaya (CORPORATE) - Spent: Rp 1.0028E7\n");
    sb.append("4 - Citra Dewi (REGULAR) - Spent: Rp 377400.0\n");
    sb.append("====================================================\n");

    return Stream.of(Arguments.of(sb.toString()));
  }

  @ParameterizedTest
  @MethodSource("generateCustomerReportData")
  void testGeneratedCustomerReport(String expectedReport) {
    String actualReport = reportGenerator.generateCustomerReport(manager.getAllCustomers(), manager.getAllOrders());
    assertEquals(expectedReport, actualReport);
  }

  private static Stream<Arguments> generateSalesReportData() {
    StringBuilder sb = new StringBuilder();
    sb.append("====================================================\n");
    sb.append("              SALES REPORT                          \n");
    sb.append("====================================================\n");
    sb.append("Generated: ").append(new java.util.Date()).append("\n\n");
    sb.append("Total Orders: 4\n");
    sb.append("Total Sales: Rp 3.3067425E7\n");
    sb.append("Total Discount: Rp 2872500.0\n");
    sb.append("Total Tax: Rp 3246925.0\n");
    sb.append("Total Shipping: Rp 303000.0\n");
    sb.append("Average Order Value: Rp 8266856.25\n\n");
    sb.append("Order Details:\n");
    sb.append("----------------------------------------------------\n");
    sb.append("Order #1001 - PAID - Rp 2.02614E7\n");
    sb.append("Order #1002 - PAID - Rp 2400625.0\n");
    sb.append("Order #1003 - PAID - Rp 1.0028E7\n");
    sb.append("Order #1004 - PAID - Rp 377400.0\n");
    sb.append("====================================================\n");

    return Stream.of(Arguments.of(sb.toString()));
  }

  @ParameterizedTest
  @MethodSource("generateSalesReportData")
  void testGeneratedSalesReport(String expectedReport) {
    String actualReport = reportGenerator.generateSalesReport(manager.getAllOrders(), manager.getAllCustomers());
    assertEquals(expectedReport, actualReport);
  }

  private static Stream<Arguments> generatedInventoryReportData() {
    StringBuilder sb = new StringBuilder();
    sb.append("====================================================\n");
    sb.append("            INVENTORY REPORT                        \n");
    sb.append("====================================================\n");
    sb.append("Generated: ").append(new java.util.Date()).append("\n\n");
    sb.append("Total Products: 7\n");
    sb.append("Out of Stock: 0\n");
    sb.append("Low Stock (<10): 1\n");
    sb.append("Total Inventory Value: Rp 2.4396E8\n\n");
    sb.append("Product List:\n");
    sb.append("----------------------------------------------------\n");
    sb.append("101 - Laptop Gaming X1 (Electronics) - Stock: 9 - Price: Rp 1.85E7\n");
    sb.append("102 - Wireless Mouse (Electronics) - Stock: 48 - Price: Rp 350000.0\n");
    sb.append("103 - Mechanical Keyboard (Electronics) - Stock: 18 - Price: Rp 1200000.0\n");
    sb.append("201 - Clean Code (Book) (Books) - Stock: 19 - Price: Rp 450000.0\n");
    sb.append("202 - Refactoring (Book) (Books) - Stock: 15 - Price: Rp 550000.0\n");
    sb.append("301 - T-Shirt Polos (Clothing) - Stock: 99 - Price: Rp 150000.0\n");
    sb.append("401 - Kopi Arabika 200g (Food) - Stock: 78 - Price: Rp 95000.0\n");
    sb.append("====================================================\n");

    return Stream.of(Arguments.of(sb.toString()));
  }

  @ParameterizedTest
  @MethodSource("generatedInventoryReportData")
  void testGenerateSalesReport(String expectedReport) {
    String actualReport = reportGenerator.generateInventoryReport(manager.getAllProducts());
    assertEquals(expectedReport, actualReport);
  }
}
