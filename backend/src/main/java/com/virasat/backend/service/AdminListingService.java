
package com.virasat.backend.service;

import com.virasat.backend.entity.ServiceListing;
import com.virasat.backend.enums.ListingStatus;
import com.virasat.backend.repository.ServiceListingRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AdminListingService {

    private final ServiceListingRepository serviceListingRepository;

    public AdminListingService(
            ServiceListingRepository serviceListingRepository) {
        this.serviceListingRepository = serviceListingRepository;
    }

    // Get all pending service listings
    public List<ServiceListing> getPendingListings() {

        return serviceListingRepository.findByStatus(
                ListingStatus.PENDING
        );
    }

    // Approve or reject a provider listing
    @Transactional
    public ServiceListing reviewListing(
            Long listingId,
            ListingStatus decision,
            String adminRemarks) {

        // Only APPROVED and REJECTED decisions are allowed
        if (decision != ListingStatus.APPROVED &&
                decision != ListingStatus.REJECTED) {

            throw new IllegalArgumentException(
                    "Only APPROVED or REJECTED decisions are allowed."
            );
        }

        // Find the listing
        ServiceListing listing = serviceListingRepository
                .findById(listingId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Service listing not found."
                        )
                );

        // Only pending listings can be reviewed
        if (listing.getStatus() != ListingStatus.PENDING) {

            throw new IllegalArgumentException(
                    "Only pending listings can be reviewed."
            );
        }

        // Save the administrator's decision and remarks
        listing.setStatus(decision);
        listing.setAdminRemarks(adminRemarks);

        return serviceListingRepository.save(listing);
    }
}
