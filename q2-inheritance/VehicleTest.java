// Name: KUPUALOR RAPHAEL DELALI | Student ID: 22491242 | Question: Q2 (Inheritance)

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = {
            new Trotro("GR-1234-24", 15, 3.00, "Circle - Madina"),
            new Taxi("GW-4410-23", 10.00, true),
            new IntercityBus("GT-8821-25", 45, 25.00, "STC"),
            new VipBus("AS-9001-25", 40, 30.00, "OA Travel", true)
        };

        double km = 20.0;
        for (Vehicle v : fleet) {
            System.out.printf("%s | 20km Fare: GHS %.2f%n", v.getDetails(), v.calculateFare(km));
        }
    }
}