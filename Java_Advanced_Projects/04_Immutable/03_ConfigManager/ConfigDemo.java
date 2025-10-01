import java.util.HashMap;
import java.util.Map;

public class ConfigDemo {
    public static void main(String[] args) {
        Map<String, String> base = new HashMap<>();
        base.put("mode", "prod");
        base.put("timeout", "30s");

        AppConfig v1 = new AppConfig("AppCfg", base);
        AppConfig v2 = v1.withEntry("region", "ap-south-1");
        AppConfig v3 = v2.without("timeout");

        System.out.println("v1: " + v1);
        System.out.println("v2: " + v2);
        System.out.println("v3: " + v3);

        // Prove immutability
        try {
            v3.getEntries().put("hack", "fail");
        } catch (UnsupportedOperationException e) {
            System.out.println("Entries immutable: " + e.getClass().getSimpleName());
        }
    }
}
