// Name: Damoah Ebenezer | Student ID: 22488654 | Question 4
public class SmsNotification extends Notification implements Schedulable {
    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() { return "SMS"; }

    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null && getRecipient().matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        double parts = Math.ceil(getMessage().length() / 160.0);
        return Math.round(parts * 5) / 100.0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Scheduled SMS to " + getRecipient() + " at " + dateTime;
    }
}
