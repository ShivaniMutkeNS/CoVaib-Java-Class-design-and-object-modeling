import java.util.Arrays;

public final class StringAlgos {
    // O(n) time, O(1) space (ignoring input) palindrome check with two pointers
    public static boolean isPalindrome(String s) {
        int i = 0, j = s.length() - 1;
        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) return false;
            i++; j--;
        }
        return true;
    }

    // Anagram check using counting for ASCII (fast, no extra objects)
    public static boolean isAnagramAscii(String a, String b) {
        if (a.length() != b.length()) return false;
        int[] cnt = new int[256];
        for (int i = 0; i < a.length(); i++) cnt[a.charAt(i)]++;
        for (int i = 0; i < b.length(); i++) if (--cnt[b.charAt(i)] < 0) return false;
        return true;
    }

    // Unicode-safe anagram check using char[] sort
    public static boolean isAnagramUnicode(String a, String b) {
        if (a.length() != b.length()) return false;
        char[] ca = a.toCharArray();
        char[] cb = b.toCharArray();
        Arrays.sort(ca);
        Arrays.sort(cb);
        return Arrays.equals(ca, cb);
    }
}
