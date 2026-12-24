// Name: 22491242 | Student ID: 22491242 | Question: Q4 (Abstraction)

public class SmsNotification extends Notification implements Schedulable {
    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null && getRecipient().matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        int len = getMessage() == null ? 0 : getMessage().length();
        int segments = Math.max(1, (int) Math.ceil(len / 160.0));
        return segments * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return String.format("Scheduled SMS to %s for %s", getRecipient(), dateTime);
    }
}