package sender;
import notification.*;
import sender.*;

public interface MessageSender {
    void send(String recipient, String message);
    String getType();
}