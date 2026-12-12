
package com.virasat.backend.service;

import com.virasat.backend.entity.ProviderApplication;
import com.virasat.backend.entity.User;
import com.virasat.backend.enums.ProviderApplicationStatus;
import com.virasat.backend.enums.UserRole;
import com.virasat.backend.repository.ProviderApplicationRepository;
import com.virasat.backend.repository.UserRepository;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AdminProviderApplicationService {

    private final ProviderApplicationRepository applicationRepository;
    private final UserRepository userRepository;

    public AdminProviderApplicationService(
            ProviderApplicationRepository applicationRepository,
            UserRepository userRepository) {

        this.applicationRepository = applicationRepository;
        this.userRepository = userRepository;
    }

    // Get all applications waiting for review
    @Transactional(readOnly = true)
    public List<ProviderApplication> getPendingApplications() {

        return applicationRepository.findByStatus(
                ProviderApplicationStatus.PENDING
        );
    }

    // Approve or reject a provider application
    @Transactional
    public ProviderApplication reviewApplication(
            Long applicationId,
            ProviderApplicationStatus decision,
            String remarks) {

        // Only APPROVED or REJECTED decisions are allowed
        if (decision != ProviderApplicationStatus.APPROVED &&
                decision != ProviderApplicationStatus.REJECTED) {

            throw new IllegalArgumentException(
                    "Review decision must be APPROVED or REJECTED."
            );
        }

        // Find the application
        ProviderApplication application =
                applicationRepository.findById(applicationId)
                        .orElseThrow(() ->
                                new IllegalArgumentException(
                                        "Provider application not found."
                                )
                        );

        // Prevent reviewing an application twice
        if (application.getStatus() != ProviderApplicationStatus.PENDING) {
            throw new IllegalArgumentException(
                    "This application has already been reviewed."
            );
        }

        // Save administrator's decision
        application.setStatus(decision);
        application.setAdminRemarks(remarks);
        application.setReviewedAt(LocalDateTime.now());

        // Grant PROVIDER role only after approval
        if (decision == ProviderApplicationStatus.APPROVED) {

            User applicant = application.getUser();

            applicant.getRoles().add(UserRole.PROVIDER);

            userRepository.save(applicant);
        }

        return applicationRepository.save(application);
    }
}
