
package com.virasat.backend.service;

import com.virasat.backend.entity.ProviderApplication;
import com.virasat.backend.entity.User;
import com.virasat.backend.enums.ProviderApplicationStatus;
import com.virasat.backend.repository.ProviderApplicationRepository;
import com.virasat.backend.repository.UserRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProviderApplicationService {

    private final ProviderApplicationRepository applicationRepository;
    private final UserRepository userRepository;

    public ProviderApplicationService(
            ProviderApplicationRepository applicationRepository,
            UserRepository userRepository) {

        this.applicationRepository = applicationRepository;
        this.userRepository = userRepository;
    }

    // Submit a new provider application
    @Transactional
    public ProviderApplication submitApplication(
            String email,
            ProviderApplication application) {

        // Find the logged-in user
        User user = userRepository.findByEmailIgnoreCase(email)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found."));

        // Prevent multiple pending applications
        List<ProviderApplication> existingApplications =
                applicationRepository.findByUserIdAndStatus(
                        user.getId(),
                        ProviderApplicationStatus.PENDING
                );

        if (!existingApplications.isEmpty()) {
            throw new IllegalArgumentException(
                    "You already have a pending provider application."
            );
        }

        // Validate required information
        if (application.getBusinessName() == null ||
                application.getBusinessName().isBlank()) {
            throw new IllegalArgumentException(
                    "Business name is required."
            );
        }

        if (application.getServiceCategory() == null ||
                application.getServiceCategory().isBlank()) {
            throw new IllegalArgumentException(
                    "Service category is required."
            );
        }

        if (application.getAddress() == null ||
                application.getAddress().isBlank()) {
            throw new IllegalArgumentException(
                    "Business address is required."
            );
        }

        if (application.getContactPhone() == null ||
                application.getContactPhone().isBlank()) {
            throw new IllegalArgumentException(
                    "Contact phone is required."
            );
        }

        // Attach the application to the logged-in user
        application.setUser(user);

        // Never trust a status supplied by the applicant
        application.setStatus(ProviderApplicationStatus.PENDING);

        // Do not allow applicants to set administrator remarks
        application.setAdminRemarks(null);
        application.setReviewedAt(null);

        return applicationRepository.save(application);
    }

    // Get applications submitted by a user
    @Transactional(readOnly = true)
    public List<ProviderApplication> getMyApplications(String email) {

        User user = userRepository.findByEmailIgnoreCase(email)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found."));

        return applicationRepository.findByUserId(user.getId());
    }
}
