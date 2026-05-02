package service;

import model.Canteen;
import model.Food;
import model.Order;
import model.Student;
import util.IdUtil;
import util.InputUtil;

public class StudentService {

    public static void studentMain() {
        while (true) {
            System.out.println("\n--- STUDENT ---");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("0. Back");

            int ch = InputUtil.readInt("Enter choice: ");
            if (ch == 0) {
                return;
            }

            if (ch == 1) {
                register();
            } else if (ch == 2) {
                login();
            } else {
                System.out.println("Invalid choice!");
            }
        }
    }

    private static void register() {
        System.out.println("\n--- STUDENT REGISTER ---");
        String name = InputUtil.readLine("Name: ");
        String roll = InputUtil.readLine("Roll Number: ");
        String email = InputUtil.readLine("Email: ");
        String phone = InputUtil.readLine("Phone : ");
        String password = InputUtil.readLine("Create Password: ");

        if (name.trim().length() == 0 || roll.trim().length() == 0) {
            System.out.println("Name/Roll cannot be empty!");
            return;
        }

        if (password.trim().length() == 0) {
            System.out.println("Password cannot be empty!");
            return;
        }

        if (DataStore.findStudentByRoll(roll) != null) {
            System.out.println("Roll Number already registered!");
            return;
        }

        if (!isValidNecEmail(email)) {
            System.out.println("Invalid Email! Use only @nec.edu.in mail.");
            return;
        }

        if (!isValidPhone(phone)) {
            System.out.println("Invalid Phone Number! Enter exactly 10 digits.");
            return;
        }

        Student s = new Student(name.trim(), roll.trim(), email.trim(), phone.trim(), password.trim());
        boolean ok = DataStore.addStudent(s);

        if (ok) {
            System.out.println("Registration Successful! Now login.");
        } else {
            System.out.println("Student storage full!");
        }
    }

    private static void login() {
        System.out.println("\n--- STUDENT LOGIN ---");
        String roll = InputUtil.readLine("Roll Number: ");
        String password = InputUtil.readLine("Password: ");

        Student s = DataStore.findStudentByRoll(roll);

        if (s == null) {
            System.out.println("Student not registered!");
            return;
        }

        if (!s.getPassword().equals(password)) {
            System.out.println("Incorrect Password!");
            return;
        }

        System.out.println("Login Successful! Welcome, " + s.getName());
        studentMenuAfterLogin(s);
    }

    private static void studentMenuAfterLogin(Student s) {
        while (true) {
            System.out.println("\n--- STUDENT MENU ---");
            System.out.println("1. View Canteens");
            System.out.println("2. Rate Canteen");
            System.out.println("3. Order Food");
            System.out.println("0. Logout");

            int ch = InputUtil.readInt("Enter choice: ");
            if (ch == 0) {
                return;
            }

            if (ch == 1) {
                listCanteens();
            } else if (ch == 2) {
                rateCanteen();
            } else if (ch == 3) {
                orderFlow(s);
            } else {
                System.out.println("Invalid choice!");
            }
        }
    }

    private static void listCanteens() {
        System.out.println("\n--- CANTEENS ---");
        for (int i = 0; i < DataStore.canteenCount; i++) {
            Canteen c = DataStore.canteens[i];
            System.out.println(c.getId() + " | " + c.getName()
                    + " | Rating: " + String.format("%.2f", c.getRating()));
        }
    }

    private static void rateCanteen() {
        listCanteens();
        int cid = InputUtil.readInt("Enter Canteen ID to rate: ");
        Canteen c = DataStore.findCanteenById(cid);

        if (c == null) {
            System.out.println("Invalid Canteen ID!");
            return;
        }

        int rating = InputUtil.readInt("Enter rating (1-5): ");
        if (rating < 1 || rating > 5) {
            System.out.println("Invalid rating!");
            return;
        }

        c.addRating(rating);
        System.out.println("Thank you! Rating submitted.");
    }

    private static void orderFlow(Student s) {
        listCanteens();
        int cid = InputUtil.readInt("Select Canteen ID: ");
        Canteen c = DataStore.findCanteenById(cid);

        if (c == null) {
            System.out.println("Canteen not found!");
            return;
        }

        viewMenu(c);

        Food[] selectedFoods = new Food[20];
        int[] qtyList = new int[20];
        int count = 0;
        int total = 0;

        while (true) {
            int fid = InputUtil.readInt("Enter Food ID (0 to finish): ");
            if (fid == 0) {
                break;
            }

            Food f = c.findFoodById(fid);
            if (f == null || !f.isAvailable()) {
                System.out.println("Food not available!");
                continue;
            }

            int qty = InputUtil.readInt("Enter Quantity: ");
            if (qty <= 0) {
                System.out.println("Invalid quantity!");
                continue;
            }

            selectedFoods[count] = f;
            qtyList[count] = qty;
            total += f.getPrice() * qty;
            count++;

            System.out.println("Item added to order.");
        }

        if (count == 0) {
            System.out.println("No food selected!");
            return;
        }

        System.out.println("\n--- BILL ---");
        System.out.println("Canteen : " + c.getName());
        System.out.println("Student : " + s.getName() + " (" + s.getRollNo() + ")");
        for (int i = 0; i < count; i++) {
            System.out.println(selectedFoods[i].getName() + " x " + qtyList[i]
                    + " = $" + (selectedFoods[i].getPrice() * qtyList[i]));
        }
        System.out.println("Total Amount : $" + total);

        System.out.println("\nPayment Mode:");
        System.out.println("1. Cash on Pickup");
        System.out.println("2. UPI");
        int pm = InputUtil.readInt("Choose: ");

        String mode = "CASH";
        String upi = "-";

        if (pm == 2) {
            mode = "UPI";
            upi = InputUtil.readLine("Enter UPI ID: ");
            if (upi.trim().length() == 0) {
                System.out.println("UPI ID cannot be empty!");
                return;
            }
            System.out.println("UPI Payment Successful .");
        } else if (pm == 1) {
            System.out.println("Cash on Pickup Selected.");
        } else {
            System.out.println("Invalid payment choice!");
            return;
        }

        String pickup = IdUtil.pickupCode();

        for (int i = 0; i < count; i++) {
            int orderId = DataStore.globalOrderId++;
            Order o = new Order(orderId, s.getName(),
                    selectedFoods[i].getId(),
                    selectedFoods[i].getName(),
                    qtyList[i],
                    selectedFoods[i].getPrice() * qtyList[i],
                    mode,
                    upi,
                    pickup);
            c.addOrder(o);
        }

        System.out.println("\nOrder Placed Successfully!");
        System.out.println("Pickup Code : " + pickup);
        System.out.println("Collect all items using this code.");
    }

    private static void viewMenu(Canteen c) {
        System.out.println("\n--- MENU (" + c.getName() + ") ---");
        for (int i = 0; i < c.getFoodCount(); i++) {
            Food f = c.getFoods()[i];
            if (f.isAvailable()) {
                System.out.println(f.getId() + " | " + f.getName() + " | $" + f.getPrice());
            }
        }
    }

    private static boolean isValidNecEmail(String email) {
        if (email == null) {
            return false;
        }
        email = email.trim().toLowerCase();
        return email.endsWith("@nec.edu.in") && email.indexOf('@') > 0;
    }

    private static boolean isValidPhone(String phone) {
        if (phone == null) {
            return false;
        }
        phone = phone.trim();
        if (phone.length() != 10) {
            return false;
        }

        for (int i = 0; i < phone.length(); i++) {
            char c = phone.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
        }
        return true;
    }
}