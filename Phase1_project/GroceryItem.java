public class GroceryItem {
    int id;
    String name;
    int quantity;

    public GroceryItem(int id, String name, int quantity) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
    }

    public void reduceQuantity(int amount) {
        this.quantity -= amount;
    }

    public String toFile() {
        return id + "," + name + "," + quantity;
    }

    public static GroceryItem fromFile(String line) {
        String[] parts = line.split(",");
        return new GroceryItem(Integer.parseInt(parts[0]), parts[1], Integer.parseInt(parts[2]));
    }
}