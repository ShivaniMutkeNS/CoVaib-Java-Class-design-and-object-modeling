// Cloneable game entity to duplicate state quickly
public class GameEntity implements Cloneable {
    private String name;
    private int hp;
    private int attack;

    public GameEntity(String name, int hp, int attack) {
        this.name = name;
        this.hp = hp;
        this.attack = attack;
    }

    public void setName(String name) { this.name = name; }
    public String getName() { return name; }
    public int getHp() { return hp; }
    public int getAttack() { return attack; }

    @Override
    protected GameEntity clone() throws CloneNotSupportedException {
        return (GameEntity) super.clone(); // shallow is fine since only primitives/immutable
    }

    @Override
    public String toString() {
        return name + "(HP=" + hp + ", ATK=" + attack + ")";
    }
}
