
package com.virasat.backend.controller;

import com.virasat.backend.dto.AdminReviewRequest;
import com.virasat.backend.dto.ProviderApplicationResponse;
import com.virasat.backend.entity.ProviderApplication;
import com.virasat.backend.service.AdminProviderApplicationService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/provider-applications")
public class AdminProviderApplicationController {

    private final AdminProviderApplicationService adminService;

    public AdminProviderApplicationController(
            AdminProviderApplicationService adminService) {
        this.adminService = adminService;
    }

    // View all pending provider applications
    @GetMapping("/pending")
    public ResponseEntity<List<ProviderApplicationResponse>>
            getPendingApplications() {

        List<ProviderApplicationResponse> applications =
                adminService.getPendingApplications()
                        .stream()
                        .map(ProviderApplicationResponse::new)
                        .toList();

        return ResponseEntity.ok(applications);
    }

    // Approve or reject a provider application
    @PutMapping("/{id}/review")
    public ResponseEntity<ProviderApplicationResponse> reviewApplication(
            @PathVariable Long id,
            @Valid @RequestBody AdminReviewRequest request) {

        ProviderApplication reviewedApplication =
                adminService.reviewApplication(
                        id,
                        request.getStatus(),
                        request.getAdminRemarks()
                );

        return ResponseEntity.ok(
                new ProviderApplicationResponse(reviewedApplication)
        );
    }
}
