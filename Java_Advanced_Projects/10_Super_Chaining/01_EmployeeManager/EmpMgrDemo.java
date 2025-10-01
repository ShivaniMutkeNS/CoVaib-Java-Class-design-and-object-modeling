public class EmpMgrDemo {
    public static void main(String[] args) {
        Employee e = new Employee("Alice", 101);
        Manager m1 = new Manager();
        Manager m2 = new Manager("Bob", 201, "Engineering");
        System.out.println(e);
        System.out.println(m1);
        System.out.println(m2);
    }
}
