// PromotionalNotification.java
package notification;

import sender.MessageSender;

public class PromotionalNotification extends Notification {
    public PromotionalNotification(MessageSender sender, String recipient) {
        super(sender, recipient);
    }

    @Override
    public void send(String message) {
        System.out.println("🎯 PROMOTIONAL via " + sender.getType() + " to " + recipient);
        sender.send(recipient, "🎁 " + message);
        System.out.println("--- Promotional notification sent ---\n");
    }

    @Override
    public String getNotificationType() {
        return "PROMOTIONAL";
    }
}