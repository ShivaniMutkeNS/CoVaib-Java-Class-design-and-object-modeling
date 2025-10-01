import java.util.ArrayList;
import java.util.List;

// Generic payment processor demonstrating covariance
public class PaymentProcessor<T extends Payment> {
    private final List<T> processed = new ArrayList<>();

    public void process(T payment) {
        // pretend to route to gateway
        processed.add(payment);
        System.out.println("Processed: " + payment);
    }

    // Covariant read-only view
    public List<? extends Payment> history() {
        return processed;
    }
}
