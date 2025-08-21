package com.miniproject.foodorders;

import org.bson.Document;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final AuthService authService = new AuthService();
    private static final MenuService menuService = new MenuService();
    private static final OrderService orderService = new OrderService();

    public static void main(String[] args) {
        System.out.println("=== Food Ordering Console App ===");
        SeedData.insertDemoData();

        while (true) {
            System.out.println("\nSelect role:");
            System.out.println("1. Customer");
            System.out.println("2. Restaurant Owner");
            System.out.println("3. Delivery Partner");
            System.out.println("4. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 4) break;

            System.out.print("Enter email: ");
            String email = sc.nextLine();
            System.out.print("Enter password: ");
            String password = sc.nextLine();

            Document user = authService.login(email, password);
            if (user == null) {
                System.out.println("❌ Invalid login!");
                continue;
            }

            switch (choice) {
                case 1 -> customerMenu(user);
                case 2 -> ownerMenu(user);
                case 3 -> deliveryMenu(user);
            }
        }
        System.out.println("👋 Exiting. Goodbye!");
    }

    private static void customerMenu(Document user) {
        while (true) {
            System.out.println("\n--- Customer Menu ---");
            System.out.println("1. View Menu");
            System.out.println("2. Place Order");
            System.out.println("3. Track My Orders");
            System.out.println("4. Logout");
            int ch = sc.nextInt(); sc.nextLine();

            switch (ch) {
                case 1 -> menuService.getAllMenuItems()
                        .forEach(i -> System.out.println(i.getObjectId("_id") + " | " +
                                i.getString("name") + " - " + i.getDouble("price") +
                                (i.getBoolean("inStock", true) ? "" : " (OUT OF STOCK)")));

                case 2 -> {
                    System.out.print("Enter menu item ID to order: ");
                    String id = sc.nextLine();
                    menuService.getMenuItemById(id).ifPresentOrElse(item -> {
                        orderService.createOrder(user, List.of(item));
                        System.out.println("✅ Order placed!");
                    }, () -> System.out.println("❌ Item not found."));
                }
                case 3 -> orderService.getOrdersByUser(user.getObjectId("_id"))
                        .forEach(o -> System.out.println(o.toJson()));
                case 4 -> { return; }
            }
        }
    }

    private static void ownerMenu(Document user) {
        while (true) {
            System.out.println("\n--- Owner Menu ---");
            System.out.println("1. Add Menu Item");
            System.out.println("2. Toggle Stock");
            System.out.println("3. View All Orders");
            System.out.println("4. Logout");
            int ch = sc.nextInt(); sc.nextLine();

            switch (ch) {
                case 1 -> {
                    System.out.print("Enter item name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter price: ");
                    double price = sc.nextDouble(); sc.nextLine();
                    menuService.addMenuItem(name, price, true);
                    System.out.println("✅ Item added!");
                }
                case 2 -> {
                    System.out.print("Enter menu item ID: ");
                    String id = sc.nextLine();
                    menuService.toggleStock(id);
                    System.out.println("✅ Stock toggled!");
                }
                case 3 -> orderService.getAllOrders().forEach(o -> System.out.println(o.toJson()));
                case 4 -> { return; }
            }
        }
    }

    private static void deliveryMenu(Document user) {
        while (true) {
            System.out.println("\n--- Delivery Partner Menu ---");
            System.out.println("1. View Orders (Out for Delivery)");
            System.out.println("2. Update Order Status");
            System.out.println("3. Logout");
            int ch = sc.nextInt(); sc.nextLine();

            switch (ch) {
                case 1 -> orderService.getOrdersByStatus(OrderStatus.OUT_FOR_DELIVERY)
                        .forEach(o -> System.out.println(o.toJson()));
                case 2 -> {
                    System.out.print("Enter order ID: ");
                    String id = sc.nextLine();
                    orderService.advanceOrderStatus(id);
                    System.out.println("✅ Order status updated!");
                }
                case 3 -> { return; }
            }
        }
    }
}
