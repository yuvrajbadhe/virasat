
package com.virasat.backend.repository;

import com.virasat.backend.entity.ProviderApplication;
import com.virasat.backend.enums.ProviderApplicationStatus;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProviderApplicationRepository
        extends JpaRepository<ProviderApplication, Long> {

    // Find applications belonging to a particular user
    List<ProviderApplication> findByUserId(Long userId);

    // Find applications by their status
    List<ProviderApplication> findByStatus(
            ProviderApplicationStatus status
    );

    // Find applications belonging to a user with a particular status
    List<ProviderApplication> findByUserIdAndStatus(
            Long userId,
            ProviderApplicationStatus status
    );
}
