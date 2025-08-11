public class Order {
    int orderId;
    int customerId;
    String productName;
    int quantity;

    public Order(int orderId, int customerId, String productName, int quantity) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.productName = productName;
        this.quantity = quantity;
    }

    public String toFile() {
        return orderId + "," + customerId + "," + productName + "," + quantity;
    }

    public static Order fromFile(String line) {
        String[] parts = line.split(",");
        return new Order(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]), parts[2], Integer.parseInt(parts[3]));
    }
}