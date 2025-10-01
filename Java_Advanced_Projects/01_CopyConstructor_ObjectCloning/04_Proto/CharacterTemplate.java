public class CharacterTemplate implements Cloneable {
    private String type;
    private int baseHp;
    private int baseAtk;

    public CharacterTemplate(String type, int baseHp, int baseAtk) {
        this.type = type; this.baseHp = baseHp; this.baseAtk = baseAtk;
    }

    public String getType() { return type; }
    public int getBaseHp() { return baseHp; }
    public int getBaseAtk() { return baseAtk; }

    @Override protected CharacterTemplate clone() throws CloneNotSupportedException {
        return (CharacterTemplate) super.clone();
    }
}
