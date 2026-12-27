// Name: Damoah Ebenezer | Student ID: 22488654 | Question 4
public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() { return "Email"; }

    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        if (r == null) {
            return false;
        }
        int atPosition = r.indexOf('@');
        if (atPosition < 1) {
            return false;
        }
        return r.substring(atPosition).contains(".");
    }

    @Override
    public double getCost() { return 0; }

    @Override
    public String schedule(String dateTime) {
        return "Scheduled email to " + getRecipient() + " at " + dateTime;
    }
}
