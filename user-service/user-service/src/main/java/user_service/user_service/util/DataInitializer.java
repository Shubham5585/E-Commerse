package user_service.user_service.util;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import user_service.user_service.Entity.Role;
import user_service.user_service.Entity.User;
import user_service.user_service.repository.UserRepository;

import java.time.Instant;


@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository repo;
    private final PasswordEncoder passwordEncoder;


    @Override
    public void run(String... args) {
        if (!repo.existsByEmail("admin@example.com")) {
            User admin = User.builder()
                    .name("Admin")
                    .email("admin@example.com")
                    .password(passwordEncoder.encode("admin123"))
                    .role(Role.ROLE_ADMIN)
                    .createdAt(Instant.now())
                    .build();
            repo.save(admin);
            System.out.println("Created default admin: admin@example.com / admin123");
        }
    }
}
