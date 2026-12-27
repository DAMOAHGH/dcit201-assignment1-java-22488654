// Name: Damoah Ebenezer | Student ID: 22488654 | Question 1
import java.util.regex.Pattern;

public class MoMoWallet {
    public static final double DAILY_LIMIT = 5000.0;

    private static final Pattern PHONE_FORMAT = Pattern.compile("0\\d{9}");
    private static final Pattern PIN_FORMAT = Pattern.compile("\\d{4}");

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (phoneNumber == null || !PHONE_FORMAT.matcher(phoneNumber).matches()) {
            throw new IllegalArgumentException("Phone number must be 10 digits starting with 0");
        }
        if (pin == null || !PIN_FORMAT.matcher(pin).matches()) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits");
        }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
    }

    // Private: only the wallet itself may look at the PIN
    private boolean isCorrectPin(String attempt) {
        return attempt != null && attempt.equals(pin);
    }

    private boolean withinDailyLimit(double amount) {
        return withdrawnToday + amount <= DAILY_LIMIT;
    }

    public boolean deposit(double amount) {
        boolean ok = amount > 0;
        if (ok) {
            balance += amount;
            transactionCount++;
        }
        return ok;
    }

    public boolean withdraw(double amount, String pin) {
        boolean allowed = isCorrectPin(pin)
                && amount > 0
                && amount <= balance
                && withinDailyLimit(amount);
        if (allowed) {
            balance -= amount;
            withdrawnToday += amount;
            transactionCount++;
        }
        return allowed;
    }

    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null || to == this) {
            return false;
        }
        if (!this.withdraw(amount, pin)) {
            return false;
        }
        return to.deposit(amount);
    }

    public boolean changePin(String oldPin, String newPin) {
        if (!isCorrectPin(oldPin)) {
            return false;
        }
        if (newPin == null || !PIN_FORMAT.matcher(newPin).matches()) {
            return false;
        }
        pin = newPin;
        return true;
    }

    public String getOwnerName() { return ownerName; }
    public String getPhoneNumber() { return phoneNumber; }
    public double getBalance() { return balance; }
    public int getTransactionCount() { return transactionCount; }

    public String getMaskedPhone() {
        String firstThree = phoneNumber.substring(0, 3);
        String lastThree = phoneNumber.substring(phoneNumber.length() - 3);
        return firstThree + "****" + lastThree;
    }

    @Override
    public String toString() {
        return String.format("%s (%s): GHS %.2f", ownerName, getMaskedPhone(), balance);
    }
}
