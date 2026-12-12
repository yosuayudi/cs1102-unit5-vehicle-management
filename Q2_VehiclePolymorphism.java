import java.util.ArrayList;

/**
 * Q2: Polymorphism in Action (ArrayList<Vehicle> Loop)
 * CS 1102-01 Programming 1 - Unit 5 Assignment Activity
 */
public class Q2_VehiclePolymorphism {
    public static void main(String[] args) {
        ArrayList<Vehicle> fleet = new ArrayList<>();
        fleet.add(new Car("Toyota", "Camry", 2024, 4));
        fleet.add(new Motorbike("Yamaha", "MT-07", 2023, false));
        fleet.add(new Car("Honda", "Civic", 2025, 4));

        System.out.println("=== Q2: Vehicle Fleet Details (Polymorphism via ArrayList) ===");
        for (Vehicle v : fleet) {
            v.showDetails();
        }
    }
}
