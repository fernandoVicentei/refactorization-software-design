package userManager;

public class MongoUserRepository implements UserRepository {
    @Override
    public void saveUser(String name, String email) {
        System.out.println("Saving user to MongoDB database...");
    }
    
}
