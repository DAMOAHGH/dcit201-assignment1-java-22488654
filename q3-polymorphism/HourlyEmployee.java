// Name: Damoah Ebenezer | Student ID: 22488654 | Question 3
public class HourlyEmployee extends Employee {
    private static final int REGULAR_HOURS = 160;

    private final double hourlyRate;
    private final double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0.0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked() { return hoursWorked; }

    @Override
    public double calculatePay() {
        double regular = Math.min(hoursWorked, REGULAR_HOURS);
        double extra = Math.max(0, hoursWorked - REGULAR_HOURS);
        return regular * hourlyRate + extra * (hourlyRate * 1.5);
    }

    @Override
    public String getRole() { return "Hourly"; }
}
