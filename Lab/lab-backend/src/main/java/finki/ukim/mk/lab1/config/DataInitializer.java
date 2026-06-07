package finki.ukim.mk.lab1.config;

import finki.ukim.mk.lab1.model.domain.User;
import finki.ukim.mk.lab1.model.enums.Role;
import finki.ukim.mk.lab1.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        createUserIfNotExists(
                "User",
                "User",
                "user@gmail.com",
                "user",
                "user",
                Role.ROLE_USER
        );

        createUserIfNotExists(
                "Admin",
                "Admin",
                "admin@gmail.com",
                "admin",
                "admin",
                Role.ROLE_ADMINISTRATOR
        );
    }

    private void createUserIfNotExists(
            String name,
            String surname,
            String email,
            String username,
            String rawPassword,
            Role role
    ) {
        if (userRepository.findByUsername(username).isPresent()) {
            return;
        }

        User user = new User(
                name,
                surname,
                email,
                username,
                passwordEncoder.encode(rawPassword)
        );

        user.setRole(role);

        userRepository.save(user);
    }
}