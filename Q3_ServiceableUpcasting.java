/**
 * Q3: Interface Methods via Upcasting and Dynamic Method Dispatch
 * CS 1102-01 Programming 1 - Unit 5 Assignment Activity
 */
public class Q3_ServiceableUpcasting {
    public static void main(String[] args) {
        System.out.println("=== Q3: Vehicle Maintenance (Upcasting via Serviceable) ===");
        Serviceable service1 = new Car("Toyota", "Camry", 2024, 4);
        Serviceable service2 = new Motorbike("Yamaha", "MT-07", 2023, false);

        service1.scheduleService();
        service1.completeService();

        service2.scheduleService();
        service2.completeService();
    }
}
