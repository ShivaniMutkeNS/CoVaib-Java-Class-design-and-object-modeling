public class Vehicle {
    protected String make;
    protected String model;

    public Vehicle() {
        this("Generic", "Base");
    }

    public Vehicle(String make, String model) {
        this.make = make;
        this.model = model;
    }

    @Override public String toString() { return make + " " + model; }
}
