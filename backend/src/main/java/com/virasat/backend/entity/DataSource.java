
package com.virasat.backend.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "data_sources")
public class DataSource {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String sourceName;

    @Column(length = 200)
    private String datasetName;

    @Column(length = 1000)
    private String officialUrl;

    @Column(length = 200)
    private String licenceName;

    @Column(length = 100)
    private String licenceVersion;

    @Column(length = 1000)
    private String licenceUrl;

    @Column(length = 1000)
    private String termsUrl;

    // Null means that permission has not yet been verified.
    private Boolean commercialUseAllowed;

    private Boolean attributionRequired;

    @Column(length = 1000)
    private String attributionText;

    @Column(length = 500)
    private String storagePermission;

    @Column(length = 500)
    private String redistributionPermission;

    @Column(length = 500)
    private String rateLimitNotes;

    private LocalDateTime reviewedAt;

    @Column(nullable = false, length = 30)
    private String approvalStatus = "PENDING";

    @Column(nullable = false)
    private Boolean active = false;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    public DataSource() {
    }

    @PrePersist
    protected void onCreate() {
        LocalDateTime now = LocalDateTime.now();
        createdAt = now;
        updatedAt = now;
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSourceName() {
        return sourceName;
    }

    public void setSourceName(String sourceName) {
        this.sourceName = sourceName;
    }

    public String getDatasetName() {
        return datasetName;
    }

    public void setDatasetName(String datasetName) {
        this.datasetName = datasetName;
    }

    public String getOfficialUrl() {
        return officialUrl;
    }

    public void setOfficialUrl(String officialUrl) {
        this.officialUrl = officialUrl;
    }

    public String getLicenceName() {
        return licenceName;
    }

    public void setLicenceName(String licenceName) {
        this.licenceName = licenceName;
    }

    public String getLicenceVersion() {
        return licenceVersion;
    }

    public void setLicenceVersion(String licenceVersion) {
        this.licenceVersion = licenceVersion;
    }

    public String getLicenceUrl() {
        return licenceUrl;
    }

    public void setLicenceUrl(String licenceUrl) {
        this.licenceUrl = licenceUrl;
    }

    public String getTermsUrl() {
        return termsUrl;
    }

    public void setTermsUrl(String termsUrl) {
        this.termsUrl = termsUrl;
    }

    public Boolean getCommercialUseAllowed() {
        return commercialUseAllowed;
    }

    public void setCommercialUseAllowed(Boolean commercialUseAllowed) {
        this.commercialUseAllowed = commercialUseAllowed;
    }

    public Boolean getAttributionRequired() {
        return attributionRequired;
    }

    public void setAttributionRequired(Boolean attributionRequired) {
        this.attributionRequired = attributionRequired;
    }

    public String getAttributionText() {
        return attributionText;
    }

    public void setAttributionText(String attributionText) {
        this.attributionText = attributionText;
    }

    public String getStoragePermission() {
        return storagePermission;
    }

    public void setStoragePermission(String storagePermission) {
        this.storagePermission = storagePermission;
    }

    public String getRedistributionPermission() {
        return redistributionPermission;
    }

    public void setRedistributionPermission(String redistributionPermission) {
        this.redistributionPermission = redistributionPermission;
    }

    public String getRateLimitNotes() {
        return rateLimitNotes;
    }

    public void setRateLimitNotes(String rateLimitNotes) {
        this.rateLimitNotes = rateLimitNotes;
    }

    public LocalDateTime getReviewedAt() {
        return reviewedAt;
    }

    public void setReviewedAt(LocalDateTime reviewedAt) {
        this.reviewedAt = reviewedAt;
    }

    public String getApprovalStatus() {
        return approvalStatus;
    }

    public void setApprovalStatus(String approvalStatus) {
        this.approvalStatus = approvalStatus;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
