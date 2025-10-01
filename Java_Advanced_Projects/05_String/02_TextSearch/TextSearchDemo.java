import java.util.List;

public class TextSearchDemo {
    public static void main(String[] args) {
        String text = "The quick brown fox jumps over the lazy dog. The fox was quick.";

        int idx = TextSearch.indexOf(text, "quick");
        System.out.println("First indexOf 'quick': " + idx);

        List<Integer> allThe = TextSearch.findAllRegex(text, "\\bthe\\b");
        System.out.println("All 'the' (regex, case-sensitive) positions: " + allThe);

        String norm = TextSearch.normalizeLetters("Hello, World! 123");
        System.out.println("Normalized letters: '" + norm + "'");
    }
}
