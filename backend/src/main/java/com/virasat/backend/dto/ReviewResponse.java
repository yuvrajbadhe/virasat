package com.virasat.backend.dto;

import com.virasat.backend.entity.Review;
import java.time.LocalDateTime;

public class ReviewResponse {

    private Long id;
    private Long bookingId;
    private Long listingId;
    private String listingTitle;
    private Long touristId;
    private String touristName;
    private Integer rating;
    private String comment;
    private LocalDateTime createdAt;

    public ReviewResponse(Review review) {
        this.id = review.getId();
        this.bookingId = review.getBooking().getId();
        this.listingId = review.getBooking().getServiceListing().getId();
        this.listingTitle = review.getBooking().getServiceListing().getTitle();
        this.touristId = review.getTourist().getId();
        this.touristName = review.getTourist().getFullName();
        this.rating = review.getRating();
        this.comment = review.getComment();
        this.createdAt = review.getCreatedAt();
    }

    public Long getId() {
        return id;
    }

    public Long getBookingId() {
        return bookingId;
    }

    public Long getListingId() {
        return listingId;
    }

    public String getListingTitle() {
        return listingTitle;
    }

    public Long getTouristId() {
        return touristId;
    }

    public String getTouristName() {
        return touristName;
    }

    public Integer getRating() {
        return rating;
    }

    public String getComment() {
        return comment;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}