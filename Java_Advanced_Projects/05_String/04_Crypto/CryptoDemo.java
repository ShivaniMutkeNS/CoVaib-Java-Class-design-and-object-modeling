public class CryptoDemo {
    public static void main(String[] args) {
        String plain = "SecretMessage";
        String key = "k3y";
        String cipher = CryptoUtil.xorEncrypt(plain, key);
        String back = CryptoUtil.xorDecrypt(cipher, key);
        System.out.println("Cipher (hex): " + cipher);
        System.out.println("Decrypted : " + back);
    }
}
