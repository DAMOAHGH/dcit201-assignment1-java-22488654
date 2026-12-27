// Name: Damoah Ebenezer | Student ID: 22488654 | Question 4
public abstract class Notification {
    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() { return recipient; }
    public String getMessage() { return message; }

    public abstract String getChannel();
    public abstract boolean isValidRecipient();
    public abstract double getCost();

    public final String send() {
        if (!isValidRecipient()) {
            return "Could not send " + getChannel() + ": '" + recipient + "' is not a valid recipient";
        }
        String shown = message.length() > 30 ? message.substring(0, 30) + "..." : message;
        return getChannel() + " -> " + recipient + " | " + shown
                + " | GHS " + String.format("%.2f", getCost());
    }
}
