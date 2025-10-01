public class CounterDemo {
    public static void main(String[] args) {
        new GlobalCounter();
        new GlobalCounter();
        new GlobalCounter();
        System.out.println("Instances created: " + GlobalCounter.getCount());
    }
}
