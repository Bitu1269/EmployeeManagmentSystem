import java.util.HashMap;

public class Auth {

    private static HashMap<String, String> users = new HashMap<>();

    static {
        users.put("admin", "admin123");  // default admin
        users.put("user", "user123");    // normal user
    }

    public static boolean login(String username, String password) {
        return users.containsKey(username) && 
               users.get(username).equals(password);
    }

    public static boolean isAdmin(String username) {
        return username.equals("admin");
    }
}
