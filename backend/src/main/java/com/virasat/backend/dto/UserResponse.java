
package com.virasat.backend.dto;

import com.virasat.backend.enums.UserRole;
import java.time.LocalDateTime;
import java.util.Set;

// Information returned to the frontend after registration.
public class UserResponse {

    private Long id;
    private String fullName;
    private String email;
    private Set<UserRole> roles;
    private LocalDateTime createdAt;

    public UserResponse() {
    }

    public UserResponse(
            Long id,
            String fullName,
            String email,
            Set<UserRole> roles,
            LocalDateTime createdAt) {

        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.roles = roles;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public Set<UserRole> getRoles() {
        return roles;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
