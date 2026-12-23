public class Main {
    public static void main(String[] args) {
        System.out.println("=== Vehicle Management System Demo ===\n");

        Driver driver1 = new Driver("Alice Johnson", "DL-12345");
        Driver driver2 = new Driver("Bob Smith", "DL-67890");

        Car car = new Car("Toyota", 2022, 4, "Hybrid");
        Motorcycle motorcycle = new Motorcycle("Honda", 2021, true);
        Truck truck = new Truck("Ford", 2019, 15.0, 2);

        car.setDriver(driver1);
        motorcycle.setDriver(driver1); 
        truck.setDriver(driver2);

        Vehicle[] vehicles = new Vehicle[3];
        vehicles[0] = car;
        vehicles[1] = motorcycle;
        vehicles[2] = truck;

        for (int i = 0; i < vehicles.length; i++) {
            System.out.println("Processing Vehicle " + (i + 1) + ":");
            vehicles[i].startEngine();
            vehicles[i].displayInfo();
            vehicles[i].stopEngine();
            vehicles[i].displayDriverInfo();
            System.out.println();
        }

        System.out.println("=== Demo Complete ===");
    }
}
