import java.util.HashMap;
import java.util.Map;

public class ImmutableConfigDemo {
    public static void main(String[] args) {
        Map<String, String> props = new HashMap<>();
        props.put("env", "prod");
        props.put("region", "us-east-1");

        ImmutableConfig cfg = new ImmutableConfig("PaymentsApp", 50, props);
        System.out.println("App: " + cfg.getAppName());
        System.out.println("MaxConns: " + cfg.getMaxConnections());
        System.out.println("Props: " + cfg.getProperties());

        // Try to mutate source map after construction
        props.put("env", "dev");
        System.out.println("After external map change, Props: " + cfg.getProperties());

        // Try to mutate inside map (should throw UnsupportedOperationException)
        try {
            cfg.getProperties().put("newKey", "newVal");
        } catch (UnsupportedOperationException e) {
            System.out.println("Mutation blocked: " + e.getClass().getSimpleName());
        }
    }
}
