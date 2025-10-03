package sender;


public class PushSender implements MessageSender {
    @Override
    public void send(String recipient, String message) {
        System.out.println("🔔 Push to " + recipient + ": " + message);
    }

    @Override
    public String getType() {
        return "PUSH";
    }
}