package com.virasat.backend.dto;

import com.virasat.backend.enums.ListingStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class AdminListingReviewRequest {

    @NotNull(message = "Review status is required")
    private ListingStatus status;

    @Size(max = 1000, message = "Admin remarks cannot exceed 1000 characters")
    private String adminRemarks;

    public ListingStatus getStatus() {
        return status;
    }

    public void setStatus(ListingStatus status) {
        this.status = status;
    }

    public String getAdminRemarks() {
        return adminRemarks;
    }

    public void setAdminRemarks(String adminRemarks) {
        this.adminRemarks = adminRemarks;
    }
}