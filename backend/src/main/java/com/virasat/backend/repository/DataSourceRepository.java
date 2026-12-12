
package com.virasat.backend.repository;

import com.virasat.backend.entity.DataSource;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DataSourceRepository
        extends JpaRepository<DataSource, Long> {

    // Find all registered data sources
    List<DataSource> findAllByOrderBySourceNameAsc();

    // Find sources that have been approved
    List<DataSource> findByApprovalStatusAndActiveTrue(
            String approvalStatus
    );

    // Find sources by name
    List<DataSource> findBySourceNameContainingIgnoreCase(
            String sourceName
    );
}
