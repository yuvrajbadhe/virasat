
package com.virasat.backend.service;

import com.virasat.backend.entity.ServiceListing;
import com.virasat.backend.entity.User;
import com.virasat.backend.enums.ListingStatus;
import com.virasat.backend.enums.UserRole;
import com.virasat.backend.repository.ServiceListingRepository;
import com.virasat.backend.repository.UserRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ServiceListingService {

    private final ServiceListingRepository listingRepository;
    private final UserRepository userRepository;

    public ServiceListingService(
            ServiceListingRepository listingRepository,
            UserRepository userRepository) {

        this.listingRepository = listingRepository;
        this.userRepository = userRepository;
    }

    // Create a new listing for an approved provider
    @Transactional
    public ServiceListing createListing(
            String email,
            ServiceListing listing) {

        User provider = userRepository.findByEmailIgnoreCase(email)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found."));

        if (!provider.getEnabled()) {
            throw new IllegalArgumentException(
                    "Your account is disabled.");
        }

        if (!provider.getRoles().contains(UserRole.PROVIDER)) {
            throw new IllegalArgumentException(
                    "Only approved providers can create listings.");
        }

        if (listing.getTitle() == null ||
                listing.getTitle().isBlank()) {
            throw new IllegalArgumentException(
                    "Listing title is required.");
        }

        if (listing.getServiceCategory() == null ||
                listing.getServiceCategory().isBlank()) {
            throw new IllegalArgumentException(
                    "Service category is required.");
        }

        if (listing.getAddress() == null ||
                listing.getAddress().isBlank()) {
            throw new IllegalArgumentException(
                    "Address is required.");
        }

        if (listing.getCity() == null ||
                listing.getCity().isBlank()) {
            throw new IllegalArgumentException(
                    "City is required.");
        }

        if (listing.getState() == null ||
                listing.getState().isBlank()) {
            throw new IllegalArgumentException(
                    "State is required.");
        }

        if (listing.getPrice() != null &&
                listing.getPrice() < 0) {
            throw new IllegalArgumentException(
                    "Price cannot be negative.");
        }

        // Providers cannot approve their own listings
        listing.setStatus(ListingStatus.PENDING);

        // Attach the logged-in provider as owner
        listing.setProvider(provider);

        return listingRepository.save(listing);
    }

    // Get all listings belonging to the logged-in provider
    @Transactional(readOnly = true)
    public List<ServiceListing> getMyListings(String email) {

        User provider = userRepository.findByEmailIgnoreCase(email)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found."));

        return listingRepository.findByProviderId(provider.getId());
    }

    // Get all publicly approved listings
    @Transactional(readOnly = true)
    public List<ServiceListing> getApprovedListings() {

        return listingRepository.findByStatus(
                ListingStatus.APPROVED);
    }
}
