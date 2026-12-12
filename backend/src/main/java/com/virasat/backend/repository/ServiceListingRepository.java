
package com.virasat.backend.repository;

import com.virasat.backend.entity.ServiceListing;
import com.virasat.backend.enums.ListingStatus;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ServiceListingRepository
        extends JpaRepository<ServiceListing, Long> {

    @EntityGraph(attributePaths = "provider")
    List<ServiceListing> findByStatus(ListingStatus status);

    @EntityGraph(attributePaths = "provider")
    List<ServiceListing> findByProviderId(Long providerId);

    List<ServiceListing> findByProviderIdAndStatus(
            Long providerId,
            ListingStatus status
    );

    @EntityGraph(attributePaths = "provider")
    Optional<ServiceListing> findByIdAndProviderId(
            Long id,
            Long providerId
    );

    // Load the provider whenever a listing is retrieved by ID
    @Override
    @EntityGraph(attributePaths = "provider")
    Optional<ServiceListing> findById(Long id);
}
