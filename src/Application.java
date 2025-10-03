import notification.*;
import sender.*;

public class Application {
    private MessageSender emailSender;
    private MessageSender smsSender;
    private MessageSender pushSender;

    public void start() {
        System.out.println("=== NOTIFICATION SYSTEM WITH BRIDGE PATTERN ===\n");

        setupSenders();

        demoUrgentNotifications();
        demoRegularNotifications();
        demoPromotionalNotifications();
        demoBridgeBenefits();

        System.out.println("=== NOTIFICATION SYSTEM DEMO COMPLETED ===");
    }

    private void setupSenders() {
        emailSender = new EmailSender();
        smsSender = new SMSSender();
        pushSender = new PushSender();
    }

    private void demoUrgentNotifications() {
        System.out.println("1. URGENT notifications via different channels:");
        System.out.println("===============================================");

        Notification urgentEmail = new UrgentNotification(emailSender, "admin@company.com");
        Notification urgentSMS = new UrgentNotification(smsSender, "+1234567890");
        Notification urgentPush = new UrgentNotification(pushSender, "device-12345");

        urgentEmail.send("System maintenance in 15 minutes!");
        urgentSMS.send("Your account was accessed from new device");
        urgentPush.send("Server is down - immediate action required");
    }

    private void demoRegularNotifications() {
        System.out.println("2. REGULAR notifications via different channels:");
        System.out.println("================================================");

        Notification regularEmail = new RegularNotification(emailSender, "user@example.com");
        Notification regularSMS = new RegularNotification(smsSender, "+0987654321");

        regularEmail.send("Your monthly statement is ready");
        regularSMS.send("Your order has been shipped");
    }

    private void demoPromotionalNotifications() {
        System.out.println("3. PROMOTIONAL notifications:");
        System.out.println("=============================");

        Notification promoEmail = new PromotionalNotification(emailSender, "customer@shop.com");
        Notification promoSMS = new PromotionalNotification(smsSender, "+1111111111");

        promoEmail.send("Special offer: 50% off all products!");
        promoSMS.send("Flash sale: 24 hours only!");
    }

    private void demoBridgeBenefits() {
        System.out.println("4. Bridge Pattern Benefits Demonstration:");
        System.out.println("=========================================");

        Notification[] urgentNotifications = {
                new UrgentNotification(emailSender, "manager@company.com"),
                new UrgentNotification(smsSender, "+2222222222"),
                new UrgentNotification(pushSender, "device-67890")
        };

        for (Notification notification : urgentNotifications) {
            notification.send("Important security update required");
        }
    }
}
