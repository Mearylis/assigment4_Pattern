package sender;
import notification.*;
import sender.*;

public class SMSSender implements MessageSender {
    @Override
    public void send(String recipient, String message) {
        System.out.println("📱 SMS to " + recipient + ": " + message);
    }

    @Override
    public String getType() {
        return "SMS";
    }
}