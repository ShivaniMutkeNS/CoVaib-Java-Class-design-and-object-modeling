import java.io.*;

public class SerializeDemo {
    public static void main(String[] args) throws Exception {
        Person p = new Person("Alice", "s3cr3t");
        System.out.println("Before: " + p);

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("person.ser"))) {
            oos.writeObject(p);
        }
        Person read;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("person.ser"))) {
            read = (Person) ois.readObject();
        }
        System.out.println("After : " + read);
        System.out.println("Serialized file created: person.ser");
    }
}
