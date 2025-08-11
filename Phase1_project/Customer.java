public class Customer {
    int id;
    String name;

    public Customer(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public String toFile() {
        return id + "," + name;
    }

    public static Customer fromFile(String line) {
        String[] parts = line.split(",");
        return new Customer(Integer.parseInt(parts[0]), parts[1]);
    }
}