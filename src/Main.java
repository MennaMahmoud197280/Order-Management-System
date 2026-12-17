
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Store store = new Store();

        int option;

        do {
            option = showMenu(input);

            switch (option) {

                case 1:
                    viewProducts(store);
                    break;

                case 2:
                    createOrder(input, store);
                    break;

                case 3:
                    addProductToOrder(input, store);
                    break;

                case 4:
                    removeProductFromOrder(input, store);
                    break;

                case 5:
                    viewOrderDetails(input, store);
                    break;

                case 6:
                    payForOrder(input, store);
                    break;

                case 7:
                    shipOrder(input, store);
                    break;

                case 8:
                    deliverOrder(input, store);
                    break;

                case 9:
                    cancelOrder(input, store);
                    break;

                case 10:
                    viewAllOrders(store);
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Error: Invalid option.");
            }

            System.out.println();

        } while (option != 0);

        input.close();
    }

    // ================= MENU =================

    public static int showMenu(Scanner input) {

        System.out.println("===== ShopEase Order Manager =====");
        System.out.println("1. View products");
        System.out.println("2. Create new order");
        System.out.println("3. Add product to order");
        System.out.println("4. Remove product from order");
        System.out.println("5. View order details");
        System.out.println("6. Pay for order");
        System.out.println("7. Ship order");
        System.out.println("8. Mark order as delivered");
        System.out.println("9. Cancel order");
        System.out.println("10. View all orders");
        System.out.println("0. Exit");

        return readInt(input, "Choose an option: ");
    }

    // ================= VIEW PRODUCTS =================

    public static void viewProducts(Store store) {

        System.out.println("--- Product Catalog ---");

        System.out.printf("%-5s %-20s %-10s %-45s%n",
                "ID", "Name", "Price", "Pricing");

        for (Product p : store.getCatalog()) {

            System.out.printf("%-5s %-20s %-10.2f %-45s%n",
                    p.getId(),
                    p.getName(),
                    p.getBasePrice(),
                    p.getPricingNote());
        }
    }

    // ================= CREATE ORDER =================

    public static void createOrder(Scanner input, Store store) {

        try {

            System.out.println("--- Create Order ---");

            String name = readText(input, "Customer name: ");

            Order order = store.createOrder(name);

            System.out.println(
                    "Order " + order.getOrderId()
                            + " created for " + order.getCustomerName()
                            + ". Status: " + order.getStatus().getLabel()
            );

        } catch (IllegalArgumentException | IllegalStateException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // ================= ADD PRODUCT =================

    public static void addProductToOrder(Scanner input, Store store) {

        try {

            System.out.println("--- Add Product to Order ---");

            String orderId = readText(input, "Order ID: ");

            Order order = store.findOrder(orderId);

            String productId = readText(input, "Product ID: ");

            Product product = store.findProduct(productId);

            int quantity = readInt(input, "Quantity: ");

            if (quantity == -1) {
                return;
            }

            OrderItem item = order.addItem(product, quantity);

            System.out.printf(
                    "Added %d x %s to %s. Now: quantity %d, line total %.2f%n",
                    quantity,
                    product.getName(),
                    order.getOrderId(),
                    item.getQuantity(),
                    item.getTotal()
            );

        } catch (IllegalArgumentException | IllegalStateException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // ================= REMOVE PRODUCT =================

    public static void removeProductFromOrder(
            Scanner input, Store store) {

        try {

            System.out.println("--- Remove Product from Order ---");

            String orderId = readText(input, "Order ID: ");

            Order order = store.findOrder(orderId);

            String productId = readText(input, "Product ID: ");

            order.removeItem(productId);

            System.out.printf(
                    "Removed %s from %s. New total: %.2f%n",
                    productId,
                    order.getOrderId(),
                    order.calculateTotal()
            );

        } catch (IllegalArgumentException | IllegalStateException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // ================= VIEW ORDER DETAILS =================

    public static void viewOrderDetails(
            Scanner input, Store store) {

        try {

            System.out.println("--- View Order Details ---");

            String orderId = readText(input, "Order ID: ");

            Order order = store.findOrder(orderId);

            System.out.println("--------------------------------------");
            System.out.println("Order ID: " + order.getOrderId());
            System.out.println("Customer: " + order.getCustomerName());
            System.out.println("Status: " + order.getStatus().getLabel());

            System.out.println("--------------------------------------");
            System.out.println("Order Items:");

            if (order.getItems().isEmpty()) {

                System.out.println("No items in this order.");

            } else {

                System.out.printf("%-20s %-10s %-15s%n",
                        "Product", "Quantity", "Line Total");

                for (OrderItem item : order.getItems()) {

                    System.out.printf("%-20s %-10d %-15.2f%n",
                            item.getProduct().getName(),
                            item.getQuantity(),
                            item.getTotal());
                }
            }

            System.out.printf("%nOrder Total: %.2f%n",
                    order.calculateTotal());

            if (order.getAmountPaid() > 0) {

                System.out.println("Payment Details:");

                System.out.println("Payment Method: "
                        + order.getPaymentMethodName());

                System.out.printf("Payment Fee: %.2f%n",
                        order.getPaymentFee());

                System.out.printf("Amount Charged: %.2f%n",
                        order.getAmountPaid());
            }

        } catch (IllegalArgumentException | IllegalStateException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // ================= PAY FOR ORDER =================

    public static void payForOrder(Scanner input, Store store) {

        try {

            System.out.println("--- Pay for Order ---");

            String orderId = readText(input, "Order ID: ");

            Order order = store.findOrder(orderId);

            System.out.printf("Order Total: %.2f%n",
                    order.calculateTotal());

            System.out.println("Payment Methods:");
            System.out.println("1. Cash on Delivery");
            System.out.println("2. Card");
            System.out.println("3. Wallet");

            int choice = readInt(input, "Choose payment method: ");

            if (choice == -1) {
                return;
            }

            PaymentMethod method;

            switch (choice) {

                case 1:
                    method = new CashOnDelivery();
                    break;

                case 2:

                    String holderName = readText(
                            input, "Card Holder Name: ");

                    String cardNumber = readText(
                            input, "Card Number: ");

                    double limit = readDouble(
                            input, "Available Limit: ");

                    method = new CardPayment(
                            holderName, cardNumber, limit);

                    break;

                case 3:

                    String phoneNumber = readText(
                            input, "Phone Number: ");

                    double balance = readDouble(
                            input, "Wallet Balance: ");

                    method = new WalletPayment(
                            phoneNumber, balance);

                    break;

                default:
                    throw new IllegalArgumentException(
                            "Invalid payment method choice.");
            }

            boolean paid = order.pay(method);

            if (paid) {

                System.out.println("Payment successful!");

                System.out.println("Payment Method: "
                        + method.getName());

                System.out.printf("Order Total: %.2f%n",
                        order.calculateTotal());

                System.out.printf("Payment Fee: %.2f%n",
                        order.getPaymentFee());

                System.out.printf("Amount Charged: %.2f%n",
                        order.getAmountPaid());

                System.out.println("Status: "
                        + order.getStatus().getLabel());

            } else {

                System.out.println(
                        "Payment declined by " + method.getName()
                                + ". Order " + order.getOrderId()
                                + " is still PENDING."
                );
            }

        } catch (IllegalArgumentException | IllegalStateException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // ================= SHIP ORDER =================

    public static void shipOrder(Scanner input, Store store) {

        try {

            System.out.println("--- Ship Order ---");

            String orderId = readText(input, "Order ID: ");

            Order order = store.findOrder(orderId);

            order.ship();

            System.out.println(
                    "Order " + order.getOrderId()
                            + " is now " + order.getStatus().getLabel() + "."
            );

        } catch (IllegalArgumentException | IllegalStateException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // ================= DELIVER ORDER =================

    public static void deliverOrder(Scanner input, Store store) {

        try {

            System.out.println("--- Deliver Order ---");

            String orderId = readText(input, "Order ID: ");

            Order order = store.findOrder(orderId);

            order.deliver();

            System.out.println(
                    "Order " + order.getOrderId()
                            + " is now " + order.getStatus().getLabel() + "."
            );

        } catch (IllegalArgumentException | IllegalStateException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // ================= CANCEL ORDER =================

    public static void cancelOrder(Scanner input, Store store) {

        try {

            System.out.println("--- Cancel Order ---");

            String orderId = readText(input, "Order ID: ");

            Order order = store.findOrder(orderId);

            double refund = order.cancel();

            System.out.println("Order cancelled successfully.");

            if (refund > 0) {

                System.out.printf("Refund: %.2f%n", refund);

                System.out.printf("Non-refundable fee: %.2f%n",
                        order.getPaymentFee());

            } else {

                System.out.println("No refund is needed.");
            }

        } catch (IllegalArgumentException | IllegalStateException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // ================= VIEW ALL ORDERS =================

    public static void viewAllOrders(Store store) {

        System.out.println("--- All Orders ---");

        List<Order> orders = store.getAllOrders();

        if (orders.isEmpty()) {

            System.out.println("No orders yet.");
            return;
        }

        System.out.printf("%-15s %-20s %-10s %-15s %-15s%n",
                "Order ID", "Customer", "Lines", "Total", "Status");

        for (Order order : orders) {

            System.out.printf("%-15s %-20s %-10d %-15.2f %-15s%n",
                    order.getOrderId(),
                    order.getCustomerName(),
                    order.getItems().size(),
                    order.calculateTotal(),
                    order.getStatus().getLabel());
        }
    }

    // ================= INPUT METHODS =================

    public static int readInt(Scanner input, String message) {

        System.out.print(message);

        String value = input.nextLine();

        try {

            return Integer.parseInt(value.trim());

        } catch (NumberFormatException e) {

            System.out.println(
                    "Error: Please enter a valid number.");

            return -1;
        }
    }

    public static double readDouble(
            Scanner input, String message) {

        System.out.print(message);

        String value = input.nextLine();

        try {

            double number = Double.parseDouble(value.trim());

            if (!Double.isFinite(number)) {
                throw new IllegalArgumentException(
                        "Please enter a valid finite number.");
            }

            return number;

        } catch (NumberFormatException e) {

            throw new IllegalArgumentException(
                    "Please enter a valid number.");
        }
    }

    public static String readText(
            Scanner input, String message) {

        System.out.print(message);

        return input.nextLine();
    }
}
