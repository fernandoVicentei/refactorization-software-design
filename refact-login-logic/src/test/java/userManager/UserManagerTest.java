package userManager;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class UserManagerTest {

    @Mock
    private UserRepository repository;

    @Mock
    private UserValidator validator;

    @Mock
    private EmailService emailService;

    @Mock
    private ReportManager reportManager;

    @InjectMocks
    private UserManager userManager;

    @Test 
    public void shouldRegisterUserWhenDataIsValid() {
        when(validator.validate("Fernando", "fernando@example.com"))
        .thenReturn(true);
        userManager.registerUser("Fernando", "fernando@example.com");
        verify(repository).saveUser("Fernando", "fernando@example.com");

    }

}