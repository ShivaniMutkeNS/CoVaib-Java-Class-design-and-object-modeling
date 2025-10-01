public class VersDemo {
    public static void main(String[] args) throws Exception {
        Document d = new Document("doc1", "v1");
        VersionManager vm = new VersionManager();
        vm.addVersion(d);
        d.setContent("v2");
        vm.addVersion(d);
        System.out.println("History: " + vm.history());
    }
}
