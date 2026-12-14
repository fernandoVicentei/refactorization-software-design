
# Practice 01 – Clean Code & Refactoring

## Description

Practice focused on applying Clean Code principles and refactoring techniques to a Java application for user management.

The goal was to improve the code structure through separation of responsibilities, reduced coupling, and dependency injection.

## Code first version

```java
package userManager;

public class userManage {
    public void registerUser(String name, String email) {

        if (name == null || name.isEmpty()) {
            System.out.println("Invalid name");
            return;
        }

        if (email == null || email.isEmpty()) {
            System.out.println("Invalid email");
            return;
        }

        System.out.println("Saving user to database...");
        System.out.println("Sending welcome email...");
        System.out.println("Generating user report...");
    }

    public void generateReport() {
        System.out.println("Generating user report...");
    }
}
```


## Implementation

The code was reorganized into different classes and interfaces:

- `UserManager`: coordinates the user registration process.
- `UserValidator`: validates user data.
- `UserRepository`: defines the storage contract.
- `MySQLUserRepository` and `MongoUserRepository`: repository implementations.
- `EmailService`: handles email notifications.
- `ReportManager`: handles report generation.

The following concepts were applied: **SRP, DIP, and constructor-based dependency injection**.

## Technologies

- Java 25
- Maven
- JUnit 5
- Mockito

## Unit Testing

JUnit 5 and Mockito were configured to test the behavior of `UserManager`.

An initial test was implemented to verify successful user registration, using mocks to simulate dependencies and verify their interactions.

To run the tests:

```bash
mvn clean test
```

## Result

The application was reorganized into a more structured, modular, and maintainable design, with an automated unit testing setup.



