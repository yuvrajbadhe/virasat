
package com.virasat.backend.dto;

import com.virasat.backend.entity.Booking;
import com.virasat.backend.enums.BookingStatus;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class BookingResponse {

    private Long id;

    private Long touristId;
    private String touristName;

    private Long listingId;
    private String listingTitle;

    private Long providerId;
    private String providerName;

    private LocalDate requestedDate;
    private Integer numberOfGuests;
    private String message;

    private BookingStatus status;
    private String providerRemarks;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Convert Booking entity into BookingResponse
    public BookingResponse(Booking booking) {

        this.id = booking.getId();

        this.touristId = booking.getTourist().getId();
        this.touristName = booking.getTourist().getFullName();

        this.listingId = booking.getServiceListing().getId();
        this.listingTitle = booking.getServiceListing().getTitle();

        this.providerId = booking.getServiceListing().getProvider().getId();
        this.providerName = booking.getServiceListing().getProvider().getFullName();

        this.requestedDate = booking.getRequestedDate();
        this.numberOfGuests = booking.getNumberOfGuests();
        this.message = booking.getMessage();

        this.status = booking.getStatus();
        this.providerRemarks = booking.getProviderRemarks();

        this.createdAt = booking.getCreatedAt();
        this.updatedAt = booking.getUpdatedAt();
    }

    public Long getId() {
        return id;
    }

    public Long getTouristId() {
        return touristId;
    }

    public String getTouristName() {
        return touristName;
    }

    public Long getListingId() {
        return listingId;
    }

    public String getListingTitle() {
        return listingTitle;
    }

    public Long getProviderId() {
        return providerId;
    }

    public String getProviderName() {
        return providerName;
    }

    public LocalDate getRequestedDate() {
        return requestedDate;
    }

    public Integer getNumberOfGuests() {
        return numberOfGuests;
    }

    public String getMessage() {
        return message;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public String getProviderRemarks() {
        return providerRemarks;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
