public class CloneDemo {
    public static void main(String[] args) throws CloneNotSupportedException {
        GameEntity warrior = new GameEntity("Warrior", 120, 20);
        GameEntity copy = warrior.clone();
        System.out.println("Original: " + warrior);
        System.out.println("Clone   : " + copy);

        copy.setName("Warrior-Clone");
        System.out.println("After rename -> Original: " + warrior + ", Clone: " + copy);
    }
}
