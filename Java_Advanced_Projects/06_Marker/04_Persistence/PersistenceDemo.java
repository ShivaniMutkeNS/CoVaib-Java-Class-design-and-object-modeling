public class PersistenceDemo {
    public static void main(String[] args) {
        SimpleRepo repo = new SimpleRepo();
        Persistable e1 = new PersistentEntity("1", "data-one");
        repo.save(e1);
        System.out.println("Find 1: " + repo.find("1"));

        // Uncomment to see rejection of non-persistable types
        // repo.save((Persistable) (Object) "not allowed");
    }
}
