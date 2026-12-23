public class Motorcycle extends Vehicle {
    private boolean hasSidecar;

    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year); 
        this.hasSidecar = hasSidecar;
    }

    @Override
    public void startEngine() {
        String sidecarInfo = hasSidecar ? " with sidecar" : "";
        System.out.println(brand + " Motorcycle engine started!" + sidecarInfo);
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " Motorcycle engine stopped.");
    }

    public boolean hasSidecar() {
        return hasSidecar;
    }
}
