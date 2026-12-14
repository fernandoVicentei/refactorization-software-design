package userManager;

public class MySQLUserRepository implements UserRepository {
    @Override
    public void saveUser(String name, String email) {
        System.out.println("Saving user to MySQL database...");
    }
    
}
