
package com.virasat.backend.service;

import com.virasat.backend.dto.BookingRequest;
import com.virasat.backend.dto.BookingResponse;
import com.virasat.backend.entity.Booking;
import com.virasat.backend.entity.ServiceListing;
import com.virasat.backend.entity.User;
import com.virasat.backend.enums.BookingStatus;
import com.virasat.backend.enums.ListingStatus;
import com.virasat.backend.enums.UserRole;
import com.virasat.backend.repository.BookingRepository;
import com.virasat.backend.repository.ServiceListingRepository;
import com.virasat.backend.repository.UserRepository;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final ServiceListingRepository serviceListingRepository;

    public BookingService(
            BookingRepository bookingRepository,
            UserRepository userRepository,
            ServiceListingRepository serviceListingRepository) {

        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
        this.serviceListingRepository = serviceListingRepository;
    }

    // Create a new booking request
    @Transactional
    public BookingResponse createBooking(
            String touristEmail,
            BookingRequest request) {

        User tourist = userRepository.findByEmailIgnoreCase(touristEmail)
                .orElseThrow(() -> new IllegalArgumentException("Tourist not found"));

        if (!tourist.getEnabled()) {
            throw new IllegalArgumentException("Your account is disabled");
        }

        if (!tourist.getRoles().contains(UserRole.TOURIST)) {
            throw new IllegalArgumentException("Only tourists can create bookings");
        }

        ServiceListing listing = serviceListingRepository.findById(request.getListingId())
                .orElseThrow(() -> new IllegalArgumentException("Service listing not found"));

        if (listing.getStatus() != ListingStatus.APPROVED) {
            throw new IllegalArgumentException("This service is not available for booking");
        }

        if (listing.getProvider().getId().equals(tourist.getId())) {
            throw new IllegalArgumentException("You cannot book your own service");
        }

        if (request.getRequestedDate() == null ||
                request.getRequestedDate().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Booking date cannot be in the past");
        }

        if (request.getNumberOfGuests() == null ||
                request.getNumberOfGuests() < 1 ||
                request.getNumberOfGuests() > 20) {
            throw new IllegalArgumentException("Number of guests must be between 1 and 20");
        }

        Booking booking = new Booking();

        booking.setTourist(tourist);
        booking.setServiceListing(listing);
        booking.setRequestedDate(request.getRequestedDate());
        booking.setNumberOfGuests(request.getNumberOfGuests());
        booking.setMessage(request.getMessage());
        booking.setStatus(BookingStatus.REQUESTED);

        Booking savedBooking = bookingRepository.save(booking);

        return new BookingResponse(savedBooking);
    }

    // Get all bookings made by a tourist
    @Transactional(readOnly = true)
    public List<BookingResponse> getMyBookings(String touristEmail) {

        User tourist = userRepository.findByEmailIgnoreCase(touristEmail)
                .orElseThrow(() -> new IllegalArgumentException("Tourist not found"));

        return bookingRepository.findByTouristId(tourist.getId())
                .stream()
                .map(BookingResponse::new)
                .toList();
    }

    // Get all bookings received by a provider
    @Transactional(readOnly = true)
    public List<BookingResponse> getProviderBookings(String providerEmail) {

        User provider = userRepository.findByEmailIgnoreCase(providerEmail)
                .orElseThrow(() -> new IllegalArgumentException("Provider not found"));

        if (!provider.getEnabled() ||
                !provider.getRoles().contains(UserRole.PROVIDER)) {
            throw new IllegalArgumentException("You are not an active service provider");
        }

        return bookingRepository.findByServiceListingProviderId(provider.getId())
                .stream()
                .map(BookingResponse::new)
                .toList();
    }

    // Accept or reject a booking request
    @Transactional
    public BookingResponse reviewBooking(
            Long bookingId,
            String providerEmail,
            BookingStatus newStatus,
            String providerRemarks) {

        User provider = userRepository.findByEmailIgnoreCase(providerEmail)
                .orElseThrow(() -> new IllegalArgumentException("Provider not found"));

        if (!provider.getEnabled() ||
                !provider.getRoles().contains(UserRole.PROVIDER)) {
            throw new IllegalArgumentException("You are not an active service provider");
        }

        if (newStatus != BookingStatus.ACCEPTED &&
                newStatus != BookingStatus.REJECTED) {
            throw new IllegalArgumentException("Provider can only accept or reject bookings");
        }

        Booking booking = bookingRepository
                .findByIdAndServiceListingProviderId(bookingId, provider.getId())
                .orElseThrow(() -> new IllegalArgumentException("Booking not found"));

        if (booking.getStatus() != BookingStatus.REQUESTED) {
            throw new IllegalArgumentException("Only requested bookings can be reviewed");
        }

        booking.setStatus(newStatus);
        booking.setProviderRemarks(providerRemarks);

        Booking updatedBooking = bookingRepository.save(booking);

        return new BookingResponse(updatedBooking);
    }

    // Administrator views all bookings on VIRASAT
    @Transactional(readOnly = true)
    public List<BookingResponse> getAllBookings() {

        return bookingRepository.findAll()
                .stream()
                .map(BookingResponse::new)
                .toList();
    }

}


