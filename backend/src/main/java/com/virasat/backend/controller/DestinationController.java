
package com.virasat.backend.controller;

import com.virasat.backend.entity.Destination;
import com.virasat.backend.service.DestinationService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/destinations")
public class DestinationController {

    private final DestinationService destinationService;

    // Constructor injection
    public DestinationController(
            DestinationService destinationService) {

        this.destinationService = destinationService;
    }

    // GET: Retrieve all published destinations
    // Optional search: /api/destinations?keyword=Ajanta
    @GetMapping
    public ResponseEntity<List<Destination>> getAllDestinations(
            @RequestParam(required = false) String keyword) {

        List<Destination> destinations;

        if (keyword == null || keyword.isBlank()) {
            destinations = destinationService.getAllDestinations();
        } else {
            destinations = destinationService.searchDestinations(keyword);
        }

        return ResponseEntity.ok(destinations);
    }

    // GET: Retrieve one published destination by ID
    @GetMapping("/{id}")
    public ResponseEntity<Destination> getDestinationById(
            @PathVariable Long id) {

        return destinationService.getDestinationById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity
                        .status(HttpStatus.NOT_FOUND)
                        .build());
    }
}
