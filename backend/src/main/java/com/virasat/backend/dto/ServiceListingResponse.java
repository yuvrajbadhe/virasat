
package com.virasat.backend.dto;

import com.virasat.backend.entity.ServiceListing;
import com.virasat.backend.enums.ListingStatus;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ServiceListingResponse {

    private Long id;
    private Long providerId;
    private String providerName;
    private String title;
    private String serviceCategory;
    private String description;
    private String address;
    private String city;
    private String state;
    private BigDecimal price;
    private String priceUnit;
    private String imageUrl;
    private ListingStatus status;
    private String adminRemarks;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public ServiceListingResponse(ServiceListing listing) {

        this.id = listing.getId();
        this.providerId = listing.getProvider().getId();
        this.providerName = listing.getProvider().getFullName();
        this.title = listing.getTitle();
        this.serviceCategory = listing.getServiceCategory();
        this.description = listing.getDescription();
        this.address = listing.getAddress();
        this.city = listing.getCity();
        this.state = listing.getState();

        if (listing.getPrice() != null) {
            this.price = BigDecimal.valueOf(listing.getPrice());
        }

        this.priceUnit = listing.getPriceUnit();
        this.imageUrl = listing.getImageUrl();
        this.status = listing.getStatus();
        this.adminRemarks = listing.getAdminRemarks();
        this.createdAt = listing.getCreatedAt();
        this.updatedAt = listing.getUpdatedAt();
    }

    public Long getId() {
        return id;
    }

    public Long getProviderId() {
        return providerId;
    }

    public String getProviderName() {
        return providerName;
    }

    public String getTitle() {
        return title;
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

    public String getCity() {
        return city;
    }

    public String getState() {
        return state;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public String getPriceUnit() {
        return priceUnit;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public ListingStatus getStatus() {
        return status;
    }

    public String getAdminRemarks() {
        return adminRemarks;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
