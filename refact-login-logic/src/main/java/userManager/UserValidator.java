package userManager;

public class UserValidator {
     public boolean validate(String name, String email) {
        return name != null && !name.isEmpty()
                && email != null && !email.isEmpty();
    }
}
