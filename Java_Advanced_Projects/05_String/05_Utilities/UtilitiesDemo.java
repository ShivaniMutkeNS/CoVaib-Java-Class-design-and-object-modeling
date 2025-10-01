import java.util.Arrays;

public class UtilitiesDemo {
    public static void main(String[] args) {
        System.out.println("isBlank(null): " + StringUtilities.isBlank(null));
        System.out.println("isBlank('   '): " + StringUtilities.isBlank("   "));
        System.out.println("reverse('stressed'): " + StringUtilities.reverse("stressed"));
        System.out.println("repeat('ab', 3): " + StringUtilities.repeat("ab", 3));
        System.out.println("join: " + StringUtilities.join(Arrays.asList("a","b","c"), ","));
        System.out.println("replaceAll: " + StringUtilities.replaceAll("a-b-c-b", "b", "X"));
    }
}
