public class Truck extends Vehicle {
    private double capacity;
    private int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year); 
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " Truck engine started! (Capacity: " + capacity + " tons, Axles: " + numAxles + ")");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " Truck engine stopped.");
    }

    public double getCapacity() {
        return capacity;
    }

    public int getNumAxles() {
        return numAxles;
    }
}
