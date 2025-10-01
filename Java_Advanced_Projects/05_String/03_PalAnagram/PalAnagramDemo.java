public class PalAnagramDemo {
    public static void main(String[] args) {
        String s1 = "level";
        String s2 = "hello";
        System.out.println(s1 + " palindrome? " + StringAlgos.isPalindrome(s1));
        System.out.println(s2 + " palindrome? " + StringAlgos.isPalindrome(s2));

        String a = "listen";
        String b = "silent";
        String c = "sillent";
        System.out.println(a + " ~ " + b + " anagram(ASCII)? " + StringAlgos.isAnagramAscii(a,b));
        System.out.println(a + " ~ " + c + " anagram(ASCII)? " + StringAlgos.isAnagramAscii(a,c));

        String ua = "áb";
        String ub = "bá";
        System.out.println(ua + " ~ " + ub + " anagram(Unicode)? " + StringAlgos.isAnagramUnicode(ua,ub));
    }
}
