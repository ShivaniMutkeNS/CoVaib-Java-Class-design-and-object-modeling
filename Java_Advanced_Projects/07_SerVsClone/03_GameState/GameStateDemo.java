import java.util.Arrays;

public class GameStateDemo {
    public static void main(String[] args) throws Exception {
        GameState s1 = new GameState(3, 1500, Arrays.asList("sword","shield"));
        // Clone for runtime duplicate and modification
        GameState s2 = s1.clone();
        s2.addItem("potion");
        System.out.println("Original: " + s1);
        System.out.println("Clone   : " + s2);

        // Serialize to save to disk / send over network
        byte[] saved = s2.save();
        GameState loaded = GameState.load(saved);
        System.out.println("Loaded  : " + loaded);
    }
}
