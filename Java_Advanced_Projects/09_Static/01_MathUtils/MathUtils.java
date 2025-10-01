public final class MathUtils {
    private MathUtils() {}

    public static int gcd(int a, int b) {
        a = Math.abs(a); b = Math.abs(b);
        while (b != 0) { int t = a % b; a = b; b = t; }
        return a;
    }

    public static int lcm(int a, int b) {
        return Math.abs(a / gcd(a,b) * b);
    }

    public static long factorial(int n) {
        if (n < 0) throw new IllegalArgumentException("n >= 0");
        long r = 1; for (int i=2;i<=n;i++) r*=i; return r;
    }
}
