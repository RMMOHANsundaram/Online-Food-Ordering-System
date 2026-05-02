package model;

public class Canteen {

    private int id;
    private String name;
    private int revenue;

    private int totalRating;
    private int ratingCount;

    private Food[] foods;
    private int foodCount;

    private Order[] orders;
    private int orderCount;

    private String ownerPassword;

    public Canteen(int id, String name, String ownerPassword) {
        this.id = id;
        this.name = name;
        this.revenue = 0;

        this.totalRating = 0;
        this.ratingCount = 0;

        this.foods = new Food[100];
        this.foodCount = 0;

        this.orders = new Order[500];
        this.orderCount = 0;

        this.ownerPassword = ownerPassword;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getRevenue() {
        return revenue;
    }

    public String getOwnerPassword() {
        return ownerPassword;
    }

    public Food[] getFoods() {
        return foods;
    }

    public int getFoodCount() {
        return foodCount;
    }

    public Order[] getOrders() {
        return orders;
    }

    public int getOrderCount() {
        return orderCount;
    }

    public void addFood(Food f) {
        if (foodCount < foods.length) {
            foods[foodCount++] = f;
        }
    }

    public Food findFoodById(int foodId) {
        for (int i = 0; i < foodCount; i++) {
            if (foods[i].getId() == foodId) {
                return foods[i];
            }
        }
        return null;
    }

    public void addOrder(Order o) {
        if (orderCount < orders.length) {
            orders[orderCount++] = o;
            revenue += o.getTotalAmount();
        }
    }

    public void addRating(int rating) {
        totalRating += rating;
        ratingCount++;
    }

    public double getRating() {
        if (ratingCount == 0) {
            return 0.0;
        }
        return (double) totalRating / ratingCount;
    }
}