package com.virasat.backend.repository;

import com.virasat.backend.entity.Review;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {

    // Find all reviews written by a particular tourist
    List<Review> findByTouristId(Long touristId);

    // Find all reviews for a particular booking
    Optional<Review> findByBookingId(Long bookingId);

    // Find all reviews for a particular service listing
    List<Review> findByBookingServiceListingId(Long listingId);

    // Check whether a tourist has already reviewed a booking
    boolean existsByBookingIdAndTouristId(Long bookingId, Long touristId);

    // Find reviews belonging to a particular provider
    List<Review> findByBooking_ServiceListing_Provider_Id(Long providerId);

}