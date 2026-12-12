
package com.virasat.backend.dto;

import com.virasat.backend.enums.ProviderApplicationStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class AdminReviewRequest {

    @NotNull(message = "Review status is required.")
    private ProviderApplicationStatus status;

    @Size(max = 1000, message = "Remarks cannot exceed 1000 characters.")
    private String adminRemarks;

    public ProviderApplicationStatus getStatus() {
        return status;
    }

    public void setStatus(ProviderApplicationStatus status) {
        this.status = status;
    }

    public String getAdminRemarks() {
        return adminRemarks;
    }

    public void setAdminRemarks(String adminRemarks) {
        this.adminRemarks = adminRemarks;
    }
}
