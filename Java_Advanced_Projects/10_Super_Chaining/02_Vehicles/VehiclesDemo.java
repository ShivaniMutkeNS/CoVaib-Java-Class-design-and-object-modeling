public class VehiclesDemo {
    public static void main(String[] args) {
        Vehicle v = new Vehicle();
        Car c = new Car("Toyota", "Camry", 4);
        Bike b = new Bike("Giant", "Escape 3", true);
        System.out.println(v);
        System.out.println(c);
        System.out.println(b);
    }
}
