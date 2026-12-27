// Name: YOUR NAME | Student ID: YOUR ID | Question 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = {
            new Vehicle("GR-1234-24", 15, 5.0),
            new Trotro("GT-2222-23", 15, 3.0, "Madina - Circle"),
            new Taxi("GW-3333-22", 10.0, true),
            new IntercityBus("AS-4444-24", 45, 40.0, "STC"),
            new VipBus("GE-5555-25", 35, 40.0, "VIP Transport", true)
        };
        for (Vehicle v : fleet) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n", v.calculateFare(20));
        }
    }
}
