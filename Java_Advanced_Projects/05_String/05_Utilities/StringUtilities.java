import java.util.List;

// Thread-safe utilities: all methods are stateless and use local builders
public final class StringUtilities {
    private StringUtilities() {}

    public static boolean isBlank(String s) {
        if (s == null) return true;
        for (int i = 0; i < s.length(); i++) if (!Character.isWhitespace(s.charAt(i))) return false;
        return true;
    }

    public static String reverse(String s) {
        return new StringBuilder(s).reverse().toString();
    }

    public static String repeat(String s, int times) {
        if (times < 0) throw new IllegalArgumentException("times >= 0");
        StringBuilder sb = new StringBuilder(s.length() * times);
        for (int i = 0; i < times; i++) sb.append(s);
        return sb.toString();
    }

    public static String join(List<String> parts, String sep) {
        if (parts.isEmpty()) return "";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < parts.size(); i++) {
            if (i > 0) sb.append(sep);
            sb.append(parts.get(i));
        }
        return sb.toString();
    }

    // Replace all occurrences without creating intermediate strings
    public static String replaceAll(String s, String target, String repl) {
        if (target.isEmpty()) return s; // avoid infinite loop
        StringBuilder out = new StringBuilder(s.length());
        int i = 0;
        while (i <= s.length() - target.length()) {
            if (s.regionMatches(i, target, 0, target.length())) {
                out.append(repl);
                i += target.length();
            } else {
                out.append(s.charAt(i++));
            }
        }
        if (i < s.length()) out.append(s.substring(i));
        return out.toString();
    }
}
