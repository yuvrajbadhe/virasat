
package com.virasat.backend.dto;

import com.virasat.backend.entity.ProviderApplication;
import com.virasat.backend.enums.ProviderApplicationStatus;
import java.time.LocalDateTime;

public class ProviderApplicationResponse {

    private Long id;
    private String businessName;
    private String serviceCategory;
    private String description;
    private String address;
    private String contactPhone;
    private ProviderApplicationStatus status;
    private String adminRemarks;
    private LocalDateTime submittedAt;
    private LocalDateTime reviewedAt;

    public ProviderApplicationResponse(ProviderApplication application) {

        this.id = application.getId();
        this.businessName = application.getBusinessName();
        this.serviceCategory = application.getServiceCategory();
        this.description = application.getDescription();
        this.address = application.getAddress();
        this.contactPhone = application.getContactPhone();
        this.status = application.getStatus();
        this.adminRemarks = application.getAdminRemarks();
        this.submittedAt = application.getSubmittedAt();
        this.reviewedAt = application.getReviewedAt();
    }

    public Long getId() {
        return id;
    }

    public String getBusinessName() {
        return businessName;
    }

    public String getServiceCategory() {
        return serviceCategory;
    }

    public String getDescription() {
        return description;
    }

    public String getAddress() {
        return address;
    }

    public String getContactPhone() {
        return contactPhone;
    }

    public ProviderApplicationStatus getStatus() {
        return status;
    }

    public String getAdminRemarks() {
        return adminRemarks;
    }

    public LocalDateTime getSubmittedAt() {
        return submittedAt;
    }

    public LocalDateTime getReviewedAt() {
        return reviewedAt;
    }
}
