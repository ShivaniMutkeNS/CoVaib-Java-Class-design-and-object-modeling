import java.util.HashMap;
import java.util.Map;

public class ConfigDemo {
    public static void main(String[] args) throws Exception {
        Map<String,String> base = new HashMap<>();
        base.put("host","localhost");
        base.put("port","8080");
        Config c1 = new Config("ServiceCfg", base);

        // Clone for local change
        Config c2 = c1.clone();
        c2.put("port","9090");
        System.out.println("Original: " + c1);
        System.out.println("Clone   : " + c2);

        // Serialize for distributed transfer
        byte[] bytes = c2.serialize();
        Config recv = Config.deserialize(bytes);
        System.out.println("Received: " + recv);
    }
}
