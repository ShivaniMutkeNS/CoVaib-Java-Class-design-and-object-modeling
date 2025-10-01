public class EmpTransferDemo {
    public static void main(String[] args) throws Exception {
        Employee e1 = new Employee("John", new Address("1st Ave", "NYC"));
        // Clone for local what-if change
        Employee clone = e1.clone();
        clone.getAddress().setStreet("2nd Ave");
        System.out.println("Original: " + e1);
        System.out.println("Clone   : " + clone);

        // Serialize to send over network
        byte[] payload = e1.toBytes();
        Employee received = Employee.fromBytes(payload);
        System.out.println("Received: " + received);
    }
}
