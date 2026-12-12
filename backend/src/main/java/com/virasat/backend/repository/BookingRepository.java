
package com.virasat.backend.repository;

import com.virasat.backend.entity.Booking;
import com.virasat.backend.enums.BookingStatus;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    // Get all bookings made by a particular tourist
    @EntityGraph(attributePaths = {"tourist", "serviceListing", "serviceListing.provider"})
    List<Booking> findByTouristId(Long touristId);

    // Get bookings received by a particular provider
    @EntityGraph(attributePaths = {"tourist", "serviceListing", "serviceListing.provider"})
    List<Booking> findByServiceListingProviderId(Long providerId);

    // Find a booking belonging to a particular tourist
    @EntityGraph(attributePaths = {"tourist", "serviceListing", "serviceListing.provider"})
    Optional<Booking> findByIdAndTouristId(Long id, Long touristId);

    // Find a booking belonging to a particular provider
    @EntityGraph(attributePaths = {"tourist", "serviceListing", "serviceListing.provider"})
    Optional<Booking> findByIdAndServiceListingProviderId(Long id, Long providerId);

    // Get bookings by their current status
    List<Booking> findByStatus(BookingStatus status);
}
