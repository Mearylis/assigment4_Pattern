package sender;
import notification.*;
import sender.*;

public class EmailSender implements MessageSender {
    @Override
    public void send(String recipient, String message) {
        System.out.println("📧 Email to " + recipient + ": " + message);
    }

    @Override
    public String getType() {
        return "EMAIL";
    }
}