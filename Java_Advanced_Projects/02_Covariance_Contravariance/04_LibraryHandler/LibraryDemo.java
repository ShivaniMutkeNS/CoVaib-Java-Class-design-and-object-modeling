public class LibraryDemo {
    public static void main(String[] args) {
        Library base = new Library();
        SciFiLibrary scifi = new SciFiLibrary();
        System.out.println("Base: " + base.getBookById(1));
        SciFiBook sb = scifi.getBookById(42); // covariant return gives SciFiBook
        System.out.println("SciFi: " + sb + ", universe=" + sb.getUniverse());
    }
}
