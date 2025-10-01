public class Car extends Vehicle {
    private int doors;

    public Car() { this("Generic", "Car", 4); }

    public Car(String make, String model, int doors) {
        super(make, model);
        this.doors = doors;
    }

    @Override public String toString() { return super.toString() + " (" + doors + " doors)"; }
}
