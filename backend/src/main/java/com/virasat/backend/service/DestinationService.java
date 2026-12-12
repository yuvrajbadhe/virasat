
package com.virasat.backend.service;

import com.virasat.backend.entity.Destination;
import com.virasat.backend.repository.DestinationRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DestinationService {

    private final DestinationRepository destinationRepository;

    // Constructor injection
    public DestinationService(
            DestinationRepository destinationRepository) {

        this.destinationRepository = destinationRepository;
    }

    // Get all published destinations
    public List<Destination> getAllDestinations() {
        return destinationRepository.findByPublishedTrue();
    }

    // Search published destinations
    public List<Destination> searchDestinations(String keyword) {

        if (keyword == null || keyword.isBlank()) {
            return getAllDestinations();
        }

        return destinationRepository
                .findByNameContainingIgnoreCaseAndPublishedTrue(keyword);
    }

    // Get a destination by ID
    public Optional<Destination> getDestinationById(Long id) {

        return destinationRepository.findById(id)
                .filter(destination ->
                        Boolean.TRUE.equals(destination.getPublished()));
    }
}
