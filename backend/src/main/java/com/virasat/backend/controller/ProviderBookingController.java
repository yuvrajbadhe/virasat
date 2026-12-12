
package com.virasat.backend.controller;

import com.virasat.backend.dto.BookingResponse;
import com.virasat.backend.dto.ProviderBookingReviewRequest;
import com.virasat.backend.service.BookingService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/provider/bookings")
public class ProviderBookingController {

    private final BookingService bookingService;

    public ProviderBookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    // Provider views all booking requests received
    @GetMapping
    public List<BookingResponse> getProviderBookings(
            Authentication authentication) {

        return bookingService.getProviderBookings(
                authentication.getName()
        );
    }

    // Provider accepts or rejects a booking
    @PutMapping("/{id}/review")
    public BookingResponse reviewBooking(
            @PathVariable Long id,
            @Valid @RequestBody ProviderBookingReviewRequest request,
            Authentication authentication) {

        return bookingService.reviewBooking(
                id,
                authentication.getName(),
                request.getStatus(),
                request.getProviderRemarks()
        );
    }
}
