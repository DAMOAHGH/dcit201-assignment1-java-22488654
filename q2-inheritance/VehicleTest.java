// Name: Damoah Ebenezer | Student ID: 22488654 | Question 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GN-2045-24", 18, 2.50, "Ashaiman - Tema Station"),
            new Taxi("GS-5532-23", 10.00, true),
            new IntercityBus("BA-7781-22", 55, 60.00, "Metro Mass Transit"),
            new VipBus("GE-4410-25", 32, 80.00, "Aayalolo Express", true)
        };

        double km = 20;
        System.out.println("Trip length: " + km + " km");
        for (int i = 0; i < vehicles.length; i++) {
            System.out.println((i + 1) + ". " + vehicles[i].getDetails());
            System.out.printf("   Fare: GHS %.2f%n", vehicles[i].calculateFare(km));
        }

        Taxi plain = new Taxi("GS-1200-20", 10.00, false);
        System.out.println("Extra: " + plain.getDetails());
        System.out.printf("   Fare: GHS %.2f%n", plain.calculateFare(km));
    }
}
