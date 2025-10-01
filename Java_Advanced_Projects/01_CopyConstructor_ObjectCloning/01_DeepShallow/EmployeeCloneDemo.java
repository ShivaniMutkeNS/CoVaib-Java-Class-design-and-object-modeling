public class EmployeeCloneDemo {
    public static void main(String[] args) {
        try {
            // Create original employee
            Address address = new Address("123 Main St", "Tech City", "10001");
            Department dept = new Department("Engineering", "ENG");
            Employee original = new Employee("John Doe", 101, address, dept);

            System.out.println("===== Original Employee =====");
            System.out.println(original);

            // Shallow clone demonstration
            System.out.println("\n===== Shallow Clone =====");
            Employee shallowClone = (Employee) original.clone();
            System.out.println("Shallow clone before modification:");
            System.out.println(shallowClone);

            // Modify the original's address through the shallow clone
            shallowClone.getAddress().setStreet("456 Updated St");
            System.out.println("\nAfter modifying address through shallow clone:");
            System.out.println("Original: " + original.getAddress());
            System.out.println("Shallow Clone: " + shallowClone.getAddress());

            // Deep clone demonstration
            System.out.println("\n===== Deep Clone =====");
            Employee deepClone = original.deepClone();
            System.out.println("Deep clone before modification:");
            System.out.println(deepClone);

            // Modify the original's department through the deep clone
            deepClone.getAddress().setStreet("789 Deep St");
            System.out.println("\nAfter modifying address through deep clone:");
            System.out.println("Original: " + original.getAddress());
            System.out.println("Deep Clone: " + deepClone.getAddress());

            // Using copy constructor
            System.out.println("\n===== Using Copy Constructor =====");
            Employee copiedEmployee = new Employee(original);
            System.out.println("Copied employee before modification:");
            System.out.println(copiedEmployee);

            // Modify the original's department through the copied employee
            copiedEmployee.getDepartment().setName("Marketing");
            System.out.println("\nAfter modifying department through copied employee:");
            System.out.println("Original Department: " + original.getDepartment());
            System.out.println("Copied Employee Department: " + copiedEmployee.getDepartment());

        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
        }
    }
}
