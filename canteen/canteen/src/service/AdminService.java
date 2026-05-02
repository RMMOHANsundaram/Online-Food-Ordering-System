package service;

import model.Canteen;
import model.Food;
import util.InputUtil;

public class AdminService {

    public static void adminMenu() {
        while (true) {
            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1. Add Canteen");
            System.out.println("2. Canteen List");
            System.out.println("3. Menu List");
            System.out.println("0. Logout");

            int ch = InputUtil.readInt("Enter choice: ");
            if (ch == 0) {
                return;
            }

            if (ch == 1) {
                addCanteen();
            } else if (ch == 2) {
                canteenList();
            } else if (ch == 3) {
                menuListByCanteen();
            } else {
                System.out.println("Invalid choice!");
            }
        }
    }

    private static void addCanteen() {
        int id = InputUtil.readInt("Canteen ID: ");
        String name = InputUtil.readLine("Canteen Name: ");
        String ownerPass = InputUtil.readLine("Set Owner Password: ");

        if (DataStore.findCanteenById(id) != null) {
            System.out.println("Canteen ID already exists!");
            return;
        }

        Canteen c = new Canteen(id, name, ownerPass);
        DataStore.addCanteen(c);

        System.out.println("Canteen added successfully!");
        System.out.println("Owner Username: " + name);
    }

    private static void canteenList() {
        System.out.println("\n--- CANTEEN LIST ---");

        for (int i = 0; i < DataStore.canteenCount; i++) {
            Canteen c = DataStore.canteens[i];
            System.out.println(c.getId() + " | " + c.getName()
                    + " | Rating: " + String.format("%.2f", c.getRating())
                    + " | Revenue: $" + c.getRevenue());
        }
    }

    private static void menuListByCanteen() {
        System.out.println("\n--- SELECT CANTEEN ---");

        for (int i = 0; i < DataStore.canteenCount; i++) {
            System.out.println(DataStore.canteens[i].getId() + " | " + DataStore.canteens[i].getName());
        }

        int cid = InputUtil.readInt("Enter Canteen ID: ");
        Canteen c = DataStore.findCanteenById(cid);

        if (c == null) {
            System.out.println("Invalid Canteen ID!");
            return;
        }

        System.out.println("\n--- MENU LIST : " + c.getName() + " ---");
        for (int i = 0; i < c.getFoodCount(); i++) {
            Food f = c.getFoods()[i];
            System.out.println(f.getId() + " | " + f.getName() + " | $" + f.getPrice()
                    + " | " + (f.isAvailable() ? "Available" : "Not Available"));
        }
    }
}