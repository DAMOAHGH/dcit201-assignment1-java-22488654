// Name: Damoah Ebenezer | Student ID: 22488654 | Question 2
public class Taxi extends Vehicle {
    private static final double AC_EXTRA = 0.20;

    private final boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        return airConditioned ? fare + fare * AC_EXTRA : fare;
    }

    @Override
    public String getDetails() {
        String ac = airConditioned ? "Air-conditioned" : "No A/C";
        return super.getDetails() + " | " + ac;
    }
}
