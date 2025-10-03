
package notification;

import sender.MessageSender;

public abstract class Notification {
    protected MessageSender sender;
    protected String recipient;

    public Notification(MessageSender sender, String recipient) {
        this.sender = sender;
        this.recipient = recipient;
    }

    public abstract void send(String message);
    public abstract String getNotificationType();

    public String getRecipient() {
        return recipient;
    }

    public MessageSender getSender() {
        return sender;
    }
}