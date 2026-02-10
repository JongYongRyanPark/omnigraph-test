public class UserController {
    public void login(String username, String password) {
        // SQL Injection vulnerability (for testing)
        String query = "SELECT * FROM users WHERE username='" + username + "' AND password='" + password + "'";
        db.executeQuery(query);
    }
}



