package app;

import service.AdminService;
import service.DataStore;
import service.OwnerService;
import service.StudentService;
import util.InputUtil;

public class MainApp {

    public static void main(String[] args) {
        DataStore.initDefaults();

        while (true) {
            System.out.println("\n========== ONLINE CANTEEN ORDER SYSTEM ==========");
            System.out.println("1. Admin");
            System.out.println("2. Owner");
            System.out.println("3. Student");
            System.out.println("0. Exit");

            int ch = InputUtil.readInt("Enter choice: ");

            if (ch == 0) {
                System.out.println("Thank you!");
                break;
            }

            if (ch == 1) {
                adminLogin();
            } else if (ch == 2) {
                OwnerService.ownerLogin();
            } else if (ch == 3) {
                StudentService.studentMain();
            } else {
                System.out.println("Invalid choice!");
            }
        }
    }

    private static void adminLogin() {
        System.out.println("\n--- ADMIN LOGIN ---");
        String u = InputUtil.readLine("Username: ");
        String p = InputUtil.readLine("Password: ");

        if (DataStore.ADMIN_USER.equals(u) && DataStore.ADMIN_PASS.equals(p)) {
            AdminService.adminMenu();
        } else {
            System.out.println("Wrong admin credentials!");
        }
    }
}