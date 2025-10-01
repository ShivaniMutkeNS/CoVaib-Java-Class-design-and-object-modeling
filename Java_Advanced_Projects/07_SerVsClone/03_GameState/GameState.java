import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class GameState implements Serializable, Cloneable {
    private static final long serialVersionUID = 1L;
    private int level;
    private int score;
    private List<String> inventory;

    public GameState(int level, int score, List<String> inventory) {
        this.level = level;
        this.score = score;
        this.inventory = new ArrayList<>(inventory);
    }

    public int getLevel() { return level; }
    public int getScore() { return score; }
    public List<String> getInventory() { return inventory; }

    public void addItem(String item) { inventory.add(item); }

    @Override protected GameState clone() throws CloneNotSupportedException {
        GameState g = (GameState) super.clone();
        g.inventory = new ArrayList<>(this.inventory);
        return g;
    }

    public byte[] save() throws IOException {
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        try (ObjectOutputStream oos = new ObjectOutputStream(bos)) { oos.writeObject(this); }
        return bos.toByteArray();
    }

    public static GameState load(byte[] data) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(data))) {
            return (GameState) ois.readObject();
        }
    }

    @Override public String toString() { return "lvl="+level+", score="+score+", inv="+inventory; }
}
