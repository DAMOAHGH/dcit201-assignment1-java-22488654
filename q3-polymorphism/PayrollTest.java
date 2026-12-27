// Name: Damoah Ebenezer | Student ID: 22488654 | Question 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = new Employee[4];
        staff[0] = new Employee("Efua Sarpong", "S201", 4800);
        staff[1] = new HourlyEmployee("Joe Annan", "S202", 22, 168);
        staff[2] = new CommissionEmployee("Mavis Opoku", "S203", 1800, 42000, 0.035);
        staff[3] = new Intern("Kelvin Asare", "S204");

        System.out.println("Payroll for the month:");
        for (Employee e : staff) {
            System.out.println("  " + e);
        }

        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        Employee chosen = staff[0];
        System.out.printf("%s, default bonus: GHS %.2f%n", chosen.getName(), Payroll.calculateBonus(chosen));
        System.out.printf("%s, 15%% bonus: GHS %.2f%n", chosen.getName(), Payroll.calculateBonus(chosen, 15));

        System.out.println("Descriptions:");
        for (Employee e : staff) {
            System.out.println("  " + Payroll.describe(e));
        }

        Employee shortMonth = new HourlyEmployee("Ama Tetteh", "S205", 22, 100);
        System.out.println("Under 160 hours: " + shortMonth);
        Employee exact = new HourlyEmployee("Paa Kwesi", "S206", 22, 160);
        System.out.println("Exactly 160 hours: " + exact);
    }
}
