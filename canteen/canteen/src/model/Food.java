package model;

public class Food {
    private int id;
    private String name;
    private int price; // in rupees (printed as $)
    private boolean available;

    public Food(int id, String name, int price, boolean available) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.available = available;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getPrice() { return price; }
    public boolean isAvailable() { return available; }

    public void setPrice(int price) { this.price = price; }
    public void setAvailable(boolean available) { this.available = available; }
}