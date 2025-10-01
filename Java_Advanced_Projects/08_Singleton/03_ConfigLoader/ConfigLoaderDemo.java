public class ConfigLoaderDemo {
    public static void main(String[] args) {
        ConfigLoader cfg = ConfigLoader.getInstance();
        System.out.println("env=" + cfg.get("env"));
        System.out.println("region=" + cfg.get("region"));
    }
}
