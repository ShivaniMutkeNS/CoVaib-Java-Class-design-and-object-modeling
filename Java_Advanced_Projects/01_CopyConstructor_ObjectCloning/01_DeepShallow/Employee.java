public class Employee implements Cloneable {
    private String name;
    private int id;
    private Address address;
    private Department department;

    public Employee(String name, int id, Address address, Department department) {
        this.name = name;
        this.id = id;
        this.address = address;
        this.department = department;
    }

    // Copy constructor for deep copy
    public Employee(Employee employee) {
        this.name = employee.name;
        this.id = employee.id;
        
        // Deep copy of Address
        this.address = new Address(employee.address);
        
        // Deep copy of Department
        this.department = new Department(employee.department);
    }

    // Shallow clone
    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    // Deep clone
    public Employee deepClone() throws CloneNotSupportedException {
        Employee cloned = (Employee) super.clone();
        
        // Manually clone mutable fields
        cloned.address = new Address(this.address);
        cloned.department = new Department(this.department);
        
        return cloned;
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public Address getAddress() { return address; }
    public void setAddress(Address address) { this.address = address; }
    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }

    @Override
    public String toString() {
        return String.format("Employee [id=%d, name=%s, address=%s, department=%s]", 
                id, name, address, department);
    }
}
