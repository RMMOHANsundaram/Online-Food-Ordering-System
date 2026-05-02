package service;

import model.Canteen;
import model.Food;
import model.Order;
import util.InputUtil;

public class OwnerService {

    public static void ownerLogin() {

        System.out.println("\n--- OWNER LOGIN ---");

        String username = InputUtil.readLine("Enter Canteen Name (Username): ");
        String password = InputUtil.readLine("Enter Password: ");

        Canteen c = DataStore.findCanteenByName(username);

        if (c == null) {
            System.out.println("Canteen not found!");
            return;
        }

        if (!c.getOwnerPassword().equals(password)) {
            System.out.println("Incorrect Password!");
            return;
        }

        System.out.println("Login Successful! Welcome Owner of " + c.getName());

        ownerMenu(c);
    }


    private static void ownerMenu(Canteen c) {

        while (true) {

            System.out.println("\n===== OWNER MENU : " + c.getName() + " =====");
            System.out.println("1. View Menu");
            System.out.println("2. Add Food");
            System.out.println("3. Update Food Price");
            System.out.println("4. Change Food Availability");
            System.out.println("5. View Revenue");
            System.out.println("6. Total Orders Count");
            System.out.println("7. View Orders");
            System.out.println("8. Mark Order Delivered");
            System.out.println("0. Logout");

            int ch = InputUtil.readInt("Enter choice: ");

            if (ch == 0) {
                return;
            }

            else if (ch == 1) {
                viewMenu(c);
            }

            else if (ch == 2) {
                addFood(c);
            }

            else if (ch == 3) {
                updatePrice(c);
            }

            else if (ch == 4) {
                changeAvailability(c);
            }

            else if (ch == 5) {
                System.out.println("Total Revenue: $" + c.getRevenue());
            }

            else if (ch == 6) {
                System.out.println("Total Orders: " + c.getOrderCount());
            }

            else if (ch == 7) {
                viewOrders(c);
            }

            else if (ch == 8) {
                markDelivered(c);
            }

            else {
                System.out.println("Invalid choice!");
            }
        }
    }


    private static void viewMenu(Canteen c) {

        System.out.println("\n--- MENU (" + c.getName() + ") ---");

        if (c.getFoodCount() == 0) {
            System.out.println("No food items available.");
            return;
        }

        for (int i = 0; i < c.getFoodCount(); i++) {

            Food f = c.getFoods()[i];

            System.out.println(
                    f.getId() + " | " +
                    f.getName() + " | $" +
                    f.getPrice() + " | " +
                    (f.isAvailable() ? "Available" : "Not Available")
            );
        }
    }


    private static void addFood(Canteen c) {

        int fid = InputUtil.readInt("Food ID: ");

        if (c.findFoodById(fid) != null) {
            System.out.println("Food ID already exists!");
            return;
        }

        String name = InputUtil.readLine("Food Name: ");
        int price = InputUtil.readInt("Food Price: ");

        Food f = new Food(fid, name, price, true);

        c.addFood(f);

        System.out.println("Food added successfully!");
    }


    private static void updatePrice(Canteen c) {

        int fid = InputUtil.readInt("Enter Food ID: ");

        Food f = c.findFoodById(fid);

        if (f == null) {
            System.out.println("Food not found!");
            return;
        }

        int newPrice = InputUtil.readInt("Enter New Price: ");

        f.setPrice(newPrice);

        System.out.println("Price updated successfully!");
    }


    private static void changeAvailability(Canteen c) {

        System.out.println("\n--- CHANGE FOOD AVAILABILITY ---");

        viewMenu(c);

        int fid = InputUtil.readInt("Enter Food ID: ");

        Food f = c.findFoodById(fid);

        if (f == null) {
            System.out.println("Food not found!");
            return;
        }

        System.out.println("1. Set Available");
        System.out.println("2. Set Not Available");

        int ch = InputUtil.readInt("Choose: ");

        if (ch == 1) {
            f.setAvailable(true);
            System.out.println("Food marked as Available.");
        }

        else if (ch == 2) {
            f.setAvailable(false);
            System.out.println("Food marked as Not Available.");
        }

        else {
            System.out.println("Invalid choice!");
        }
    }


    private static void viewOrders(Canteen c) {

        System.out.println("\n--- ORDERS ---");

        if (c.getOrderCount() == 0) {
            System.out.println("No orders placed yet.");
            return;
        }

        for (int i = 0; i < c.getOrderCount(); i++) {

            Order o = c.getOrders()[i];

            System.out.println(
                    "OrderID: " + o.getOrderId() +
                    " | Student: " + o.getStudentName() +
                    " | Food: " + o.getFoodName() +
                    " | Qty: " + o.getQty() +
                    " | Amount: $" + o.getTotalAmount() +
                    " | Pickup Code: " + o.getPickupCode() +
                    " | Status: " + (o.isDelivered() ? "Delivered" : "Pending")
            );
        }
    }


    private static void markDelivered(Canteen c) {

        System.out.println("\n--- MARK ORDER DELIVERED ---");

        if (c.getOrderCount() == 0) {
            System.out.println("No orders available.");
            return;
        }

        String pickup = InputUtil.readLine("Enter Pickup Code: ");

        boolean found = false;

        for (int i = 0; i < c.getOrderCount(); i++) {

            Order o = c.getOrders()[i];

            if (o.getPickupCode().equalsIgnoreCase(pickup)) {

                found = true;

                if (!o.isDelivered()) {

                    o.setDelivered(true);

                    System.out.println("Order Delivered Successfully!");

                } else {

                    System.out.println("Order already delivered.");

                }
            }
        }

        if (!found) {
            System.out.println("Invalid Pickup Code!");
        }
    }
}