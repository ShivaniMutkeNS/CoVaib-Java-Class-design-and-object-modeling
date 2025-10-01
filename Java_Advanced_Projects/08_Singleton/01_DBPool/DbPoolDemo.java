public class DbPoolDemo {
    public static void main(String[] args) {
        DbPool pool = DbPool.getInstance();
        String c1 = pool.acquire();
        String c2 = pool.acquire();
        System.out.println("Acquired: " + c1 + ", " + c2);
        System.out.println("Pool size now: " + pool.size());
        pool.release(c1);
        System.out.println("Released one. Pool size: " + pool.size());
    }
}
