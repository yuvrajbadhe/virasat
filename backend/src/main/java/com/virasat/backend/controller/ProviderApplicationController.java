
package com.virasat.backend.controller;

import com.virasat.backend.dto.ProviderApplicationRequest;
import com.virasat.backend.dto.ProviderApplicationResponse;
import com.virasat.backend.entity.ProviderApplication;
import com.virasat.backend.service.ProviderApplicationService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/provider-applications")
public class ProviderApplicationController {

    private final ProviderApplicationService applicationService;

    public ProviderApplicationController(
            ProviderApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    // Submit a provider application
    @PostMapping
    public ResponseEntity<ProviderApplicationResponse> submitApplication(
            @Valid @RequestBody ProviderApplicationRequest request,
            Authentication authentication) {

        ProviderApplication application = new ProviderApplication();

        application.setBusinessName(request.getBusinessName());
        application.setServiceCategory(request.getServiceCategory());
        application.setDescription(request.getDescription());
        application.setAddress(request.getAddress());
        application.setContactPhone(request.getContactPhone());

        ProviderApplication savedApplication =
                applicationService.submitApplication(
                        authentication.getName(),
                        application
                );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ProviderApplicationResponse(savedApplication));
    }

    // View applications belonging to the logged-in user
    @GetMapping("/my")
    public ResponseEntity<List<ProviderApplicationResponse>> getMyApplications(
            Authentication authentication) {

        List<ProviderApplicationResponse> applications =
                applicationService.getMyApplications(
                        authentication.getName()
                )
                .stream()
                .map(ProviderApplicationResponse::new)
                .toList();

        return ResponseEntity.ok(applications);
    }
}
