// Name: KUPUALOR RAPHAEL DELALI | Student ID: 22491242 | Question: Q4 (Abstraction)

public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "EMAIL";
    }

    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        if (r == null) {
            return false;
        }
        int at = r.indexOf('@');
        return at > 0 && r.indexOf('.', at) > at + 1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return String.format("Scheduled EMAIL to %s for %s", getRecipient(), dateTime);
    }
}