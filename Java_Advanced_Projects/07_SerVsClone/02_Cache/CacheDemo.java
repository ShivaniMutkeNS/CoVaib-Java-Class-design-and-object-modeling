import java.io.*;

public class CacheDemo {
    public static void main(String[] args) throws Exception {
        CacheItem item = new CacheItem("session", "abc123");
        // Clone for runtime duplicate
        CacheItem copy = item.clone();
        copy.setValue("xyz789");
        System.out.println("Original: " + item);
        System.out.println("Clone   : " + copy);

        // Serialize for persistence across restarts
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("cache.ser"))) {
            oos.writeObject(item);
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("cache.ser"))) {
            CacheItem restored = (CacheItem) ois.readObject();
            System.out.println("Restored : " + restored);
        }
    }
}
