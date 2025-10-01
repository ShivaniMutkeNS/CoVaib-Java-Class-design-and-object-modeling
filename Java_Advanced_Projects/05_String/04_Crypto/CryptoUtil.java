import java.nio.charset.StandardCharsets;

// Simple XOR-based encryption/decryption demonstrating minimal String allocations
public final class CryptoUtil {
    private CryptoUtil() {}

    public static String xorEncrypt(String plain, String key) {
        byte[] p = plain.getBytes(StandardCharsets.UTF_8);
        byte[] k = key.getBytes(StandardCharsets.UTF_8);
        byte[] out = new byte[p.length];
        for (int i = 0; i < p.length; i++) out[i] = (byte) (p[i] ^ k[i % k.length]);
        return bytesToHex(out);
    }

    public static String xorDecrypt(String hexCipher, String key) {
        byte[] c = hexToBytes(hexCipher);
        byte[] k = key.getBytes(StandardCharsets.UTF_8);
        byte[] out = new byte[c.length];
        for (int i = 0; i < c.length; i++) out[i] = (byte) (c[i] ^ k[i % k.length]);
        return new String(out, StandardCharsets.UTF_8);
    }

    // Helpers without creating many temp strings
    private static String bytesToHex(byte[] data) {
        char[] hex = new char[data.length * 2];
        final char[] DIGITS = "0123456789abcdef".toCharArray();
        for (int i = 0; i < data.length; i++) {
            int v = data[i] & 0xFF;
            hex[i * 2] = DIGITS[v >>> 4];
            hex[i * 2 + 1] = DIGITS[v & 0x0F];
        }
        return new String(hex);
    }

    private static byte[] hexToBytes(String hex) {
        int len = hex.length();
        if (len % 2 != 0) throw new IllegalArgumentException("hex length must be even");
        byte[] out = new byte[len / 2];
        for (int i = 0; i < len; i += 2) {
            int hi = Character.digit(hex.charAt(i), 16);
            int lo = Character.digit(hex.charAt(i+1), 16);
            if (hi < 0 || lo < 0) throw new IllegalArgumentException("invalid hex");
            out[i/2] = (byte) ((hi << 4) + lo);
        }
        return out;
    }
}
