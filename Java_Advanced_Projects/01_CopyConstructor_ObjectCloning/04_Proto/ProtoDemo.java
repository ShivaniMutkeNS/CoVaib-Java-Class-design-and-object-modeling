public class ProtoDemo {
    public static void main(String[] args) throws Exception {
        CharacterTemplate warrior = new CharacterTemplate("Warrior", 120, 20);
        CharacterTemplate mage = new CharacterTemplate("Mage", 80, 35);

        // Clone templates to create instances quickly
        CharacterTemplate w1 = warrior.clone();
        CharacterTemplate m1 = mage.clone();

        System.out.println("Spawned: " + w1.getType() + " HP=" + w1.getBaseHp() + " ATK=" + w1.getBaseAtk());
        System.out.println("Spawned: " + m1.getType() + " HP=" + m1.getBaseHp() + " ATK=" + m1.getBaseAtk());
    }
}
