public class Bike extends Vehicle {
    private boolean geared;

    public Bike() { this("Generic", "Bike", true); }

    public Bike(String make, String model, boolean geared) {
        super(make, model);
        this.geared = geared;
    }

    @Override public String toString() { return super.toString() + (geared ? " (geared)" : " (single-speed)"); }
}
