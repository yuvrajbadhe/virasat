
package com.virasat.backend.controller;

import com.virasat.backend.dto.AdminListingReviewRequest;
import com.virasat.backend.dto.ServiceListingResponse;
import com.virasat.backend.entity.ServiceListing;
import com.virasat.backend.service.AdminListingService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/listings")
public class AdminListingController {

    private final AdminListingService adminListingService;

    public AdminListingController(
            AdminListingService adminListingService) {
        this.adminListingService = adminListingService;
    }

    // Get all pending service listings
    @GetMapping("/pending")
    public ResponseEntity<List<ServiceListingResponse>> getPendingListings() {

        List<ServiceListingResponse> listings =
                adminListingService.getPendingListings()
                        .stream()
                        .map(ServiceListingResponse::new)
                        .toList();

        return ResponseEntity.ok(listings);
    }

    // Approve or reject a listing
    @PutMapping("/{id}/review")
    public ResponseEntity<ServiceListingResponse> reviewListing(
            @PathVariable Long id,
            @Valid @RequestBody AdminListingReviewRequest request) {

        ServiceListing listing = adminListingService.reviewListing(
                id,
                request.getStatus(),
                request.getAdminRemarks()
        );

        return ResponseEntity.ok(
                new ServiceListingResponse(listing)
        );
    }
}
