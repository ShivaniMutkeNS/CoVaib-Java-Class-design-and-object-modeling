// Marker interfaces for security roles
interface AdminRole {}
interface UserRole {}

class AdminAction implements AdminRole { }
class RegularUser implements UserRole { }

class Security {
    public static boolean canAccessAdminPanel(Object principal) {
        return principal instanceof AdminRole;
    }
}
