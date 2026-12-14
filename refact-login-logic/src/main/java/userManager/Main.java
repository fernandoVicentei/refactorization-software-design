package userManager;

public class Main {
    public static void main(String[] args) {

        UserRepository repository = new MySQLUserRepository();
        UserValidator validator = new UserValidator();
        EmailService emailService = new EmailService();
        ReportManager reportManager = new ReportManager();

        UserManager userManager = new UserManager(repository, validator, emailService, reportManager);
        userManager.registerUser("Fernando Vicente", "fernando.vicente@example.com");
    }
}