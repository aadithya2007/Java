import java.io.*;
import java.util.*;

public class Main {
    static GroceryItem[] groceryItems = new GroceryItem[100];
    static int groceryItemCount = 0;

    static Order[] orders = new Order[100];
    static int orderCount = 0;

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        ensureFileExists("Order.txt");
        ensureFileExists("Customer.txt");
        ensureFileExists("GroceryItem.txt");
        loadGroceryItems();
        loadOrders();

        while (true) {
            System.out.println("1. Add item");
            System.out.println("2. View item");
            System.out.println("3. Register customer");
            System.out.println("4. Buy products");
            System.out.println("5. View order");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = Integer.parseInt(sc.nextLine());
                    System.out.print("Enter Quantity: ");
                    int quantity = Integer.parseInt(sc.nextLine());
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    GroceryItem item = new GroceryItem(id, name, quantity);
                    groceryItems[groceryItemCount++] = item;
                    appendToFile("GroceryItem.txt", item.toFile());
                    break;

                case 2:
                    for (int i = 0; i < groceryItemCount; i++) {
                        System.out.println(groceryItems[i].toFile());
                    }
                    break;

                case 3:
                    System.out.print("Enter Customer ID: ");
                    int custId = Integer.parseInt(sc.nextLine());
                    System.out.print("Enter Name: ");
                    String custName = sc.nextLine();
                    Customer customer = new Customer(custId, custName);
                    appendToFile("Customer.txt", customer.toFile());
                    break;

                case 4:
                    System.out.print("Enter Product Name: ");
                    String prodName = sc.nextLine();
                    System.out.print("Enter Quantity: ");
                    int qtyNeeded = Integer.parseInt(sc.nextLine());
                    System.out.print("Enter Customer ID: ");
                    int customerId = Integer.parseInt(sc.nextLine());

                    boolean success = false;
                    for (int i = 0; i < groceryItemCount; i++) {
                        if (groceryItems[i].name.equalsIgnoreCase(prodName) && groceryItems[i].quantity >= qtyNeeded) {
                            groceryItems[i].reduceQuantity(qtyNeeded);
                            success = true;
                            Order newOrder = new Order(generateOrderId(), customerId, prodName, qtyNeeded);
                            orders[orderCount++] = newOrder;
                            appendToFile("Order.txt", newOrder.toFile());
                            break;
                        }
                    }

                    saveGroceryItems(); 
                    System.out.println(success ? "Purchase successful!" : "Purchase failed. Item unavailable or insufficient quantity.");
                    break;

                case 5:
                    for (int i = 0; i < orderCount; i++) {
                        System.out.println(orders[i].toFile());
                    }
                    break;

                case 6:
                    System.out.println("Saving and exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    static void ensureFileExists(String filename) throws IOException {
        File file = new File(filename);
        if (!file.exists()) file.createNewFile();
    }

    static void appendToFile(String filename, String content) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename, true))) {
            writer.write(content);
            writer.newLine();
        }
    }

    static void saveGroceryItems() throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("GroceryItem.txt"))) {
            for (int i = 0; i < groceryItemCount; i++) {
                writer.write(groceryItems[i].toFile());
                writer.newLine();
            }
        }
    }

    static void loadGroceryItems() throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader("GroceryItem.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                groceryItems[groceryItemCount++] = GroceryItem.fromFile(line);
            }
        }
    }

    static void loadOrders() throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader("Order.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                orders[orderCount++] = Order.fromFile(line);
            }
        }
    }

    static int generateOrderId() {
        return (int) (System.currentTimeMillis() % 1000000);
    }
}