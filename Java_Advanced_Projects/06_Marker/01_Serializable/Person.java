import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

// Serializable custom object with custom writeObject/readObject
public class Person implements Serializable {
    private static final long serialVersionUID = 1L;

    private String name;
    private transient String password; // don't serialize in clear text

    public Person(String name, String password) {
        this.name = name;
        this.password = password;
    }

    public String getName() { return name; }
    public String getPassword() { return password; }

    // Custom serialization to store a masked password
    private void writeObject(ObjectOutputStream out) throws IOException {
        out.defaultWriteObject();
        String masked = password == null ? null : Integer.toHexString(password.hashCode());
        out.writeObject(masked);
    }

    private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
        in.defaultReadObject();
        String masked = (String) in.readObject();
        this.password = masked; // in real systems you'd not restore secrets like this
    }

    @Override public String toString() { return "Person{" + name + ", pwd=" + password + '}'; }
}
