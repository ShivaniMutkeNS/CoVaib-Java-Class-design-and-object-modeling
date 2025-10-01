import java.io.*;

public class Employee implements Serializable, Cloneable {
    private static final long serialVersionUID = 1L;

    private String name;
    private Address address;

    public Employee(String name, Address address) {
        this.name = name;
        this.address = address;
    }

    public String getName() { return name; }
    public Address getAddress() { return address; }

    public void setName(String name) { this.name = name; }
    public void setAddress(Address address) { this.address = address; }

    @Override
    protected Employee clone() throws CloneNotSupportedException {
        Employee e = (Employee) super.clone();
        e.address = address.clone(); // deep copy nested object
        return e;
    }

    // Serialize to byte[]
    public byte[] toBytes() throws IOException {
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        try (ObjectOutputStream oos = new ObjectOutputStream(bos)) {
            oos.writeObject(this);
        }
        return bos.toByteArray();
    }

    // Deserialize from byte[]
    public static Employee fromBytes(byte[] data) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(data))) {
            return (Employee) ois.readObject();
        }
    }

    @Override public String toString() {
        return name + " @ " + address;
    }
}
