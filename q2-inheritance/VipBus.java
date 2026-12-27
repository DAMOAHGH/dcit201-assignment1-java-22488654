// Name: Damoah Ebenezer | Student ID: 22488654 | Question 2
public class VipBus extends IntercityBus {
    private static final double VIP_MULTIPLIER = 1.5;

    private final boolean hasWifi;

    public VipBus(String registrationNumber, int capacity, double baseFare,
                  String company, boolean hasWifi) {
        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    @Override
    public double calculateFare(double km) {
        double standardBusFare = super.calculateFare(km);
        return VIP_MULTIPLIER * standardBusFare;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Wi-Fi: " + (hasWifi ? "available" : "not available");
    }
}
