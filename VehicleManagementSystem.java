import java.util.ArrayList;

// Q3(a): Serviceable Interface
interface Serviceable {
    void scheduleService();
    void completeService();
}

// Q2(a): Abstract Base Class Vehicle
abstract class Vehicle {
    protected String brand;
    protected String model;
    protected int year;

    public Vehicle(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    public abstract void showDetails();
}

// Q2(b) & Q3(a): Car Subclass
class Car extends Vehicle implements Serviceable {
    private int numberOfDoors;

    public Car(String brand, String model, int year, int numberOfDoors) {
        super(brand, model, year);
        this.numberOfDoors = numberOfDoors;
    }

    @Override
    public void showDetails() {
        System.out.println("Car: " + year + " " + brand + " " + model +
                " | Doors: " + numberOfDoors);
    }

    @Override
    public void scheduleService() {
        System.out.println("Scheduling full engine & brake service for Car: " + brand + " " + model);
    }

    @Override
    public void completeService() {
        System.out.println("Completed service for Car: " + brand + " " + model + ". Ready for road.");
    }
}

// Q2(b) & Q3(a): Motorbike Subclass
class Motorbike extends Vehicle implements Serviceable {
    private boolean hasSidecar;

    public Motorbike(String brand, String model, int year, boolean hasSidecar) {
        super(brand, model, year);
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void showDetails() {
        System.out.println("Motorbike: " + year + " " + brand + " " + model +
                " | Sidecar: " + (hasSidecar ? "Yes" : "No"));
    }

    @Override
    public void scheduleService() {
        System.out.println("Scheduling chain & oil check for Motorbike: " + brand + " " + model);
    }

    @Override
    public void completeService() {
        System.out.println("Completed service for Motorbike: " + brand + " " + model + ". Ready for road.");
    }
}

// Main Class (Complete Program)
public class VehicleManagementSystem {
    public static void main(String[] args) {
        // Q2(c): ArrayList storing multiple Vehicle objects (Polymorphism)
        ArrayList<Vehicle> fleet = new ArrayList<>();
        fleet.add(new Car("Toyota", "Camry", 2024, 4));
        fleet.add(new Motorbike("Yamaha", "MT-07", 2023, false));
        fleet.add(new Car("Honda", "Civic", 2025, 4));

        System.out.println("=== Q2: Vehicle Fleet Details (Polymorphism via ArrayList) ===");
        for (Vehicle v : fleet) {
            v.showDetails();
        }

        // Q3(b): Using Serviceable references (Upcasting & Dynamic Method Dispatch)
        System.out.println("\n=== Q3: Vehicle Maintenance (Upcasting via Serviceable) ===");
        Serviceable service1 = new Car("Toyota", "Camry", 2024, 4);
        Serviceable service2 = new Motorbike("Yamaha", "MT-07", 2023, false);

        service1.scheduleService();
        service1.completeService();

        service2.scheduleService();
        service2.completeService();
    }
}
