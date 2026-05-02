package service;

import model.Canteen;
import model.Food;
import model.Student;

public class DataStore {

    public static final String ADMIN_USER = "nec";
    public static final String ADMIN_PASS = "123";

    public static Canteen[] canteens = new Canteen[20];
    public static int canteenCount = 0;

    public static Student[] students = new Student[200];
    public static int studentCount = 0;

    public static int globalOrderId = 1;

    public static void initDefaults() {
        Canteen seetha = new Canteen(1, "Seetha", "123");
        Canteen mech = new Canteen(2, "Mech", "123");

        seetha.addFood(new Food(101, "Idli", 20, true));
        seetha.addFood(new Food(102, "Dosa", 35, true));
        seetha.addFood(new Food(103, "Pongal", 40, true));
        seetha.addFood(new Food(104, "Vada", 15, true));
        seetha.addFood(new Food(105, "Poori", 45, true));
        seetha.addFood(new Food(106, "Fried Rice", 70, true));
        seetha.addFood(new Food(107, "Parotta", 20, true));
        seetha.addFood(new Food(108, "Meals", 90, true));
        seetha.addFood(new Food(109, "Tea", 12, true));
        seetha.addFood(new Food(110, "Coffee", 15, true));

        mech.addFood(new Food(201, "Biryani", 120, true));
        mech.addFood(new Food(202, "Chicken Rice", 110, true));
        mech.addFood(new Food(203, "Noodles", 80, true));
        mech.addFood(new Food(204, "Sandwich", 50, true));
        mech.addFood(new Food(205, "Burger", 70, true));
        mech.addFood(new Food(206, "Pizza Slice", 90, true));
        mech.addFood(new Food(207, "Puffs", 25, true));
        mech.addFood(new Food(208, "Lemon Juice", 25, true));
        mech.addFood(new Food(209, "Egg Roll", 60, true));
        mech.addFood(new Food(210, "Samosa", 18, true));

        addCanteen(seetha);
        addCanteen(mech);

        addStudent(new Student("Mohan", "23CS001", "mohan@nec.edu.in", "9876543210", "1234"));
    }

    public static void addCanteen(Canteen c) {
        if (canteenCount < canteens.length) {
            canteens[canteenCount++] = c;
        }
    }

    public static Canteen findCanteenById(int id) {
        for (int i = 0; i < canteenCount; i++) {
            if (canteens[i].getId() == id) {
                return canteens[i];
            }
        }
        return null;
    }

    public static Canteen findCanteenByName(String name) {
        for (int i = 0; i < canteenCount; i++) {
            if (canteens[i].getName().equalsIgnoreCase(name.trim())) {
                return canteens[i];
            }
        }
        return null;
    }

    public static Student findStudentByRoll(String roll) {
        for (int i = 0; i < studentCount; i++) {
            if (students[i].getRollNo().equalsIgnoreCase(roll.trim())) {
                return students[i];
            }
        }
        return null;
    }

    public static boolean addStudent(Student s) {
        if (studentCount >= students.length) {
            return false;
        }
        students[studentCount++] = s;
        return true;
    }
}