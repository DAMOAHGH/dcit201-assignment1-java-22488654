// Name: Damoah Ebenezer | Student ID: 22488654 | Question 3
public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (int i = 0; i < staff.length; i++) {
            total = total + staff[i].calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return e.getName() + ": " + h.getHoursWorked() + " hours worked";
        }
        if (e instanceof CommissionEmployee c) {
            return e.getName() + ": sales of GHS " + String.format("%.2f", c.getSalesTotal());
        }
        return e.getName() + ": fixed amount, no hours or sales";
    }
}
