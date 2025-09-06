import java.util.*;

public class OrderTrackingSystem {
    private static Map<Integer, Order> orderMap = new HashMap<>();
    private static int orderIdCounter = 1001;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n========= ONLINE ORDER TRACKING =========");
            System.out.println("1. Place New Order");
            System.out.println("2. View All Orders");
            System.out.println("3. View Specific Order");
            System.out.println("4. Update Order Status");
            System.out.println("5. Cancel Order");
            System.out.println("6. Accept (Deliver) Order");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> placeOrder(sc);
                case 2 -> viewAllOrders();
                case 3 -> viewOrder(sc);
                case 4 -> updateStatus(sc);
                case 5 -> cancelOrder(sc);
                case 6 -> acceptOrder(sc);
                case 0 -> System.out.println("Exiting system. Thank you!");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 0);

        sc.close();
    }

    private static void placeOrder(Scanner sc) {
        System.out.print("Enter Order Name: ");
        String orderName = sc.nextLine();

        System.out.print("Enter Customer Name: ");
        String custName = sc.nextLine();

        System.out.print("Enter Customer Address: ");
        String custAddr = sc.nextLine();

        Order order = new Order(orderIdCounter++, orderName, custName, custAddr);
        orderMap.put(order.getOrderId(), order);
        System.out.println("Order placed successfully with ID: " + order.getOrderId());
    }

    private static void viewAllOrders() {
        if (orderMap.isEmpty()) {
            System.out.println("No orders available.");
            return;
        }

        System.out.println("\n================== ORDER LIST ==================");
        System.out.printf("%-8s | %-15s | %-15s | %-20s | %-15s\n", 
                          "OrderID", "Order Name", "Customer", "Address", "Status");
        System.out.println("--------------------------------------------------------------------------");

        for (Order order : orderMap.values()) {
            System.out.println(order);
        }
    }

    private static void viewOrder(Scanner sc) {
        System.out.print("Enter Order ID to view: ");
        int id = sc.nextInt();

        Order order = orderMap.get(id);
        if (order != null) {
            System.out.println("\nOrder Details:");
            System.out.printf("Order ID: %d\nOrder Name: %s\nCustomer: %s\nAddress: %s\nCurrent Status: %s\nStatus History: %s\n",
                              order.getOrderId(), order.getOrderName(), order.getCustomerName(),
                              order.getCustomerAddress(), order.getStatus(), order.getStatusHistory());
        } else {
            System.out.println("Order not found.");
        }
    }

    private static void updateStatus(Scanner sc) {
        System.out.print("Enter Order ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        Order order = orderMap.get(id);
        if (order != null) {
            System.out.println("Current status: " + order.getStatus());
            System.out.println("Choose next status:");
            System.out.println("1. Packed");
            System.out.println("2. Dispatched");
            System.out.println("3. Delivered");

            int opt = sc.nextInt();
            String newStatus = switch (opt) {
                case 1 -> "Packed";
                case 2 -> "Dispatched";
                case 3 -> "Delivered";
                default -> null;
            };

            if (newStatus != null) {
                order.updateStatus(newStatus);
                System.out.println("Status updated to: " + newStatus);
            } else {
                System.out.println("Invalid status option.");
            }
        } else {
            System.out.println("Order not found.");
        }
    }

    private static void cancelOrder(Scanner sc) {
        System.out.print("Enter Order ID to cancel: ");
        int id = sc.nextInt();

        Order order = orderMap.get(id);
        if (order != null && !order.getStatus().equalsIgnoreCase("Delivered")) {
            order.updateStatus("Canceled");
            System.out.println("Order has been canceled.");
        } else if (order != null) {
            System.out.println("Cannot cancel. Order already delivered.");
        } else {
            System.out.println("Order not found.");
        }
    }

    private static void acceptOrder(Scanner sc) {
        System.out.print("Enter Order ID to accept (mark as Delivered): ");
        int id = sc.nextInt();

        Order order = orderMap.get(id);
        if (order != null && !order.getStatus().equalsIgnoreCase("Delivered")) {
            order.updateStatus("Delivered");
            System.out.println("Order marked as Delivered.");
        } else if (order != null) {
            System.out.println("Order already delivered.");
        } else {
            System.out.println("Order not found.");
        }
    }
}
