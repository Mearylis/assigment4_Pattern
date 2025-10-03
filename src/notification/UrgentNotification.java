package notification;
import sender.MessageSender;
import notification.*;
import sender.*;

public class UrgentNotification extends Notification {
    public UrgentNotification(MessageSender sender, String recipient) {
        super(sender, recipient);
    }

    @Override
    public void send(String message) {
        System.out.println("🚨 URGENT via " + sender.getType() + " to " + recipient);
        sender.send(recipient, "🚨 " + message);
        System.out.println("--- Urgent notification sent ---\n");
    }

    @Override
    public String getNotificationType() {
        return "URGENT";
    }
}