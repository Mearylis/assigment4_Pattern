import notification.*;
import sender.*;

public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("=== NOTIFICATION SYSTEM STARTED ===\n");

            Application demo = new Application();
            demo.start();

            System.out.println("=== NOTIFICATION SYSTEM COMPLETED ===");

        } catch (Exception e) {
            System.out.println("❌ Safe error: " + e.getMessage());
        }
    }
}