import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class TextSearch {
    // Find all occurrences of a pattern using regex with a single pass matcher
    public static List<Integer> findAllRegex(String text, String regex) {
        Pattern p = Pattern.compile(regex);
        Matcher m = p.matcher(text);
        List<Integer> idx = new ArrayList<>();
        while (m.find()) idx.add(m.start());
        return idx;
    }

    // Efficient contains using sliding window without creating substrings
    public static int indexOf(String text, String pattern) {
        if (pattern.isEmpty()) return 0;
        int n = text.length(), m = pattern.length();
        if (m > n) return -1;
        char first = pattern.charAt(0);
        for (int i = 0; i <= n - m; i++) {
            if (text.charAt(i) != first) continue;
            int j = 1;
            while (j < m && text.charAt(i + j) == pattern.charAt(j)) j++;
            if (j == m) return i;
        }
        return -1;
    }

    // Build a normalized text (lowercase, remove non-letters) with StringBuilder once
    public static String normalizeLetters(String s) {
        StringBuilder sb = new StringBuilder(s.length());
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isLetter(c)) sb.append(Character.toLowerCase(c));
        }
        return sb.toString();
    }
}
