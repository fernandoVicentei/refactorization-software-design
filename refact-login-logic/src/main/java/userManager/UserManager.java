package userManager;

public class UserManager {
    private final UserRepository repository;
    private final UserValidator validator;
    private final EmailService emailService;
    private final ReportManager reportManager;

    public UserManager(
            UserRepository repository,
            UserValidator validator,
            EmailService emailService,
            ReportManager reportManager
    ) {
        this.repository = repository;
        this.validator = validator;
        this.emailService = emailService;
        this.reportManager = reportManager;
    }

    public void registerUser(String name, String email) {
        if(!this.validator.validate(name, email)){
            System.out.println("Invalid user data.");
            return;
        }
        this.repository.saveUser(name, email);
        this.emailService.sendWelcomeEmail(email);
        this.reportManager.generateReport();
    }
}
