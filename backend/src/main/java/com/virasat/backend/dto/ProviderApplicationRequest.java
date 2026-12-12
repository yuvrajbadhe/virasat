
package com.virasat.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ProviderApplicationRequest {

    @NotBlank(message = "Business name is required.")
    @Size(max = 150, message = "Business name cannot exceed 150 characters.")
    private String businessName;

    @NotBlank(message = "Service category is required.")
    @Size(max = 50, message = "Service category cannot exceed 50 characters.")
    private String serviceCategory;

    @Size(max = 2000, message = "Description cannot exceed 2000 characters.")
    private String description;

    @NotBlank(message = "Business address is required.")
    @Size(max = 500, message = "Address cannot exceed 500 characters.")
    private String address;

    @NotBlank(message = "Contact phone is required.")
    @Size(max = 20, message = "Phone number cannot exceed 20 characters.")
    private String contactPhone;

    public String getBusinessName() {
        return businessName;
    }

    public void setBusinessName(String businessName) {
        this.businessName = businessName;
    }

    public String getServiceCategory() {
        return serviceCategory;
    }

    public void setServiceCategory(String serviceCategory) {
        this.serviceCategory = serviceCategory;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getContactPhone() {
        return contactPhone;
    }

    public void setContactPhone(String contactPhone) {
        this.contactPhone = contactPhone;
    }
}
