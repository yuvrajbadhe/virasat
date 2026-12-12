package com.virasat.backend.service;

import com.virasat.backend.dto.ReviewRequest;
import com.virasat.backend.dto.ReviewResponse;
import com.virasat.backend.entity.Booking;
import com.virasat.backend.entity.Review;
import com.virasat.backend.entity.User;
import com.virasat.backend.enums.BookingStatus;
import com.virasat.backend.repository.BookingRepository;
import com.virasat.backend.repository.ReviewRepository;
import com.virasat.backend.repository.UserRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;

    public ReviewService(
            ReviewRepository reviewRepository,
            BookingRepository bookingRepository,
            UserRepository userRepository) {

        this.reviewRepository = reviewRepository;
        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
    }

    // Submit a review for a completed booking
    @Transactional
    public ReviewResponse createReview(String touristEmail, ReviewRequest request) {

        User tourist = userRepository.findByEmailIgnoreCase(touristEmail)
                .orElseThrow(() -> new IllegalArgumentException("Tourist not found"));

        if (!tourist.getEnabled()) {
            throw new IllegalArgumentException("Your account is disabled");
        }

        if (!tourist.getRoles().contains(com.virasat.backend.enums.UserRole.TOURIST)) {
            throw new IllegalArgumentException("Only tourists can submit reviews");
        }

        Booking booking = bookingRepository
                .findByIdAndTouristId(request.getBookingId(), tourist.getId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Booking not found or does not belong to you"));

        if (booking.getStatus() != BookingStatus.COMPLETED) {
            throw new IllegalArgumentException(
                    "You can review a service only after the booking is completed");
        }

        if (reviewRepository.existsByBookingIdAndTouristId(
                booking.getId(), tourist.getId())) {

            throw new IllegalArgumentException(
                    "You have already reviewed this booking");
        }

        if (request.getRating() == null
                || request.getRating() < 1
                || request.getRating() > 5) {

            throw new IllegalArgumentException(
                    "Rating must be between 1 and 5");
        }

        Review review = new Review();
        review.setBooking(booking);
        review.setTourist(tourist);
        review.setRating(request.getRating());
        review.setComment(request.getComment());

        Review savedReview = reviewRepository.save(review);

        return new ReviewResponse(savedReview);
    }

    // Get reviews written by a tourist
    @Transactional(readOnly = true)
    public List<ReviewResponse> getMyReviews(String touristEmail) {

        User tourist = userRepository.findByEmailIgnoreCase(touristEmail)
                .orElseThrow(() -> new IllegalArgumentException("Tourist not found"));

        return reviewRepository.findByTouristId(tourist.getId())
                .stream()
                .map(ReviewResponse::new)
                .toList();
    }

    // Get all reviews for a service listing
    @Transactional(readOnly = true)
    public List<ReviewResponse> getListingReviews(Long listingId) {

        return reviewRepository.findByBookingServiceListingId(listingId)
                .stream()
                .map(ReviewResponse::new)
                .toList();
    }
    // Get reviews received by the logged-in provider
@Transactional(readOnly = true)
public List<ReviewResponse> getProviderReviews(String providerEmail) {

    User provider = userRepository.findByEmailIgnoreCase(providerEmail)
            .orElseThrow(() -> new IllegalArgumentException("Provider not found"));

    if (!provider.getEnabled()) {
        throw new IllegalArgumentException("Your account is disabled");
    }

    if (!provider.getRoles().contains(
            com.virasat.backend.enums.UserRole.PROVIDER)) {
        throw new IllegalArgumentException("Only providers can view provider reviews");
    }

    return reviewRepository
            .findByBooking_ServiceListing_Provider_Id(provider.getId())
            .stream()
            .map(ReviewResponse::new)
            .toList();
}
}