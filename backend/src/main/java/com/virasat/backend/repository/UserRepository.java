
package com.virasat.backend.repository;

import com.virasat.backend.entity.User;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Find a user using their email address.
    Optional<User> findByEmailIgnoreCase(String email);

    // Check whether an email address is already registered.
    boolean existsByEmailIgnoreCase(String email);
}
