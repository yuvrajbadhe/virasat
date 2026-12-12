
package com.virasat.backend.repository;

import com.virasat.backend.entity.Destination;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DestinationRepository
        extends JpaRepository<Destination, Long> {

    // Find all destinations approved for public display
    List<Destination> findByPublishedTrue();

    // Search published destinations by name
    List<Destination> findByNameContainingIgnoreCaseAndPublishedTrue(
            String name
    );

    // Find a destination using its unique slug
    Optional<Destination> findBySlug(String slug);
}
