// RegularNotification.java
package notification;

import sender.MessageSender;

public class RegularNotification extends Notification {
    public RegularNotification(MessageSender sender, String recipient) {
        super(sender, recipient);
    }

    @Override
    public void send(String message) {
        System.out.println("📨 REGULAR via " + sender.getType() + " to " + recipient);
        sender.send(recipient, message);
        System.out.println("--- Regular notification sent ---\n");
    }

    @Override
    public String getNotificationType() {
        return "REGULAR";
    }
}