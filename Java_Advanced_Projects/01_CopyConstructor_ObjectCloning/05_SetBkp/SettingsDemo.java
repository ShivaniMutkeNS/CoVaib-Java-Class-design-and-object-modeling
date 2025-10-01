public class SettingsDemo {
    public static void main(String[] args) throws Exception {
        Settings current = new Settings();
        current.put("theme", "dark");
        current.put("lang", "en");
        // Create immutable backup using clone/copy-ctor
        Settings backup = current.clone();

        // Mutate current; backup must remain unchanged
        current.put("theme", "light");
        System.out.println("Current: " + current.view());
        System.out.println("Backup : " + backup.view());
    }
}
