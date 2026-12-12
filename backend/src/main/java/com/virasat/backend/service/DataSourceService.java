
package com.virasat.backend.service;

import com.virasat.backend.entity.DataSource;
import com.virasat.backend.repository.DataSourceRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DataSourceService {

    private final DataSourceRepository dataSourceRepository;

    public DataSourceService(
            DataSourceRepository dataSourceRepository) {

        this.dataSourceRepository = dataSourceRepository;
    }

    // Retrieve all registered data sources
    public List<DataSource> getAllDataSources() {
        return dataSourceRepository.findAllByOrderBySourceNameAsc();
    }

    // Retrieve only approved and active data sources
    public List<DataSource> getApprovedDataSources() {
        return dataSourceRepository
                .findByApprovalStatusAndActiveTrue("APPROVED");
    }

    // Search data sources by name
    public List<DataSource> searchDataSources(String keyword) {

        if (keyword == null || keyword.isBlank()) {
            return getAllDataSources();
        }

        return dataSourceRepository
                .findBySourceNameContainingIgnoreCase(keyword);
    }

    // Approve a source only after required checks pass.
    // This method must only be called by a protected admin workflow.
    @Transactional
    public DataSource approveDataSource(Long id) {

        DataSource source = dataSourceRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Data source not found."
                        )
                );

        // Check essential source information
        requireValue(source.getSourceName(), "Source name");
        requireValue(source.getOfficialUrl(), "Official URL");
        requireValue(source.getLicenceName(), "Licence name");
        requireValue(source.getLicenceUrl(), "Licence URL");
        requireValue(source.getTermsUrl(), "Terms URL");

        // Commercial permission must be explicitly confirmed
        if (!Boolean.TRUE.equals(
                source.getCommercialUseAllowed())) {

            throw new IllegalStateException(
                    "Commercial use permission must be explicitly confirmed."
            );
        }

        // Storage permission must be documented
        requireValue(
                source.getStoragePermission(),
                "Storage permission"
        );

        if (source.getStoragePermission()
                .equalsIgnoreCase("unclear")
                || source.getStoragePermission()
                .equalsIgnoreCase("restricted")) {

            throw new IllegalStateException(
                    "Storage permission is not sufficient for approval."
            );
        }

        // Attribution text is necessary when attribution is required
        if (Boolean.TRUE.equals(
                source.getAttributionRequired())) {

            requireValue(
                    source.getAttributionText(),
                    "Attribution text"
            );
        }

        // Record the approval decision
        source.setApprovalStatus("APPROVED");
        source.setActive(true);
        source.setReviewedAt(LocalDateTime.now());

        return dataSourceRepository.save(source);
    }

    private void requireValue(String value, String fieldName) {

        if (value == null || value.isBlank()) {

            throw new IllegalStateException(
                    fieldName + " must be provided before approval."
            );
        }
    }
}
