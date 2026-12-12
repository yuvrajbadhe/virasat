
package com.virasat.backend.dto;

import com.virasat.backend.enums.BookingStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ProviderBookingReviewRequest {

    // Provider's decision about the booking
    @NotNull(message = "Booking status is required")
    private BookingStatus status;

    // Optional remarks from the provider
    @Size(max = 1000, message = "Remarks cannot exceed 1000 characters")
    private String providerRemarks;

    public BookingStatus getStatus() {
        return status;
    }

    public void setStatus(BookingStatus status) {
        this.status = status;
    }

    public String getProviderRemarks() {
        return providerRemarks;
    }

    public void setProviderRemarks(String providerRemarks) {
        this.providerRemarks = providerRemarks;
    }
}
