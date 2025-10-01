public class SecurityDemo {
    public static void main(String[] args) {
        Object admin = new AdminAction();
        Object user = new RegularUser();

        System.out.println("Admin access? " + Security.canAccessAdminPanel(admin));
        System.out.println("User access?  " + Security.canAccessAdminPanel(user));
    }
}
