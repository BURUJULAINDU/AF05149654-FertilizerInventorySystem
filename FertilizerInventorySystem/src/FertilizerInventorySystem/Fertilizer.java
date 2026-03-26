package FertilizerInventorySystem;

public class Fertilizer {

    int id;
    String name;
    int quantity;
    double price;

    public Fertilizer(int id, String name, int quantity, double price) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    public void display() {
        System.out.println(id + " | " + name + " | " + quantity + " | " + price);
    }
}