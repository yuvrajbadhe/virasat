
package com.virasat.backend.service;

import com.virasat.backend.entity.User;
import com.virasat.backend.enums.UserRole;
import com.virasat.backend.repository.UserRepository;
import java.util.Locale;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Register a new tourist account.
    @Transactional
    public User registerTourist(
            String fullName,
            String email,
            String rawPassword) {

        // Check the full name.
        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException(
                    "Full name is required."
            );
        }

        // Check the email.
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException(
                    "Email is required."
            );
        }

        // Require a password of at least 8 characters.
        if (rawPassword == null || rawPassword.length() < 8) {
            throw new IllegalArgumentException(
                    "Password must contain at least 8 characters."
            );
        }

        // Normalize the email to avoid case-based duplicates.
        String normalizedEmail =
                email.trim().toLowerCase(Locale.ROOT);

        // Prevent registration with an existing email.
        if (userRepository.existsByEmailIgnoreCase(normalizedEmail)) {
            throw new IllegalArgumentException(
                    "An account with this email already exists."
            );
        }

        // Create a new user.
        User user = new User();

        user.setFullName(fullName.trim());
        user.setEmail(normalizedEmail);

        // Store a BCrypt password hash, not the original password.
        user.setPassword(passwordEncoder.encode(rawPassword));

        // Public registration always creates a tourist account.
        user.getRoles().add(UserRole.TOURIST);

        user.setEnabled(true);

        // Save the user in PostgreSQL.
        return userRepository.save(user);
    }
}
