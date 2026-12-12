
package com.virasat.backend.controller;

import com.virasat.backend.dto.ServiceListingRequest;
import com.virasat.backend.dto.ServiceListingResponse;
import com.virasat.backend.entity.ServiceListing;
import com.virasat.backend.service.ServiceListingService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
public class ServiceListingController {

    private final ServiceListingService listingService;

    public ServiceListingController(
            ServiceListingService listingService) {

        this.listingService = listingService;
    }

    // Provider creates a new service listing
    @PostMapping("/api/provider/listings")
    @ResponseStatus(HttpStatus.CREATED)
    public ServiceListingResponse createListing(
            @Valid @RequestBody ServiceListingRequest request,
            Authentication authentication) {

        ServiceListing listing = new ServiceListing();

        listing.setTitle(request.getTitle());
        listing.setServiceCategory(request.getServiceCategory());
        listing.setDescription(request.getDescription());
        listing.setAddress(request.getAddress());
        listing.setCity(request.getCity());
        listing.setState(request.getState());

        if (request.getPrice() != null) {
            listing.setPrice(request.getPrice().doubleValue());
        }

        listing.setPriceUnit(request.getPriceUnit());
        listing.setImageUrl(request.getImageUrl());

        ServiceListing savedListing =
                listingService.createListing(
                        authentication.getName(),
                        listing
                );

        return new ServiceListingResponse(savedListing);
    }

    // Provider views their own listings
    @GetMapping("/api/provider/listings/my")
    public List<ServiceListingResponse> getMyListings(
            Authentication authentication) {

        return listingService.getMyListings(
                authentication.getName()
        )
        .stream()
        .map(ServiceListingResponse::new)
        .toList();
    }

    // Public visitors see only approved listings
    @GetMapping("/api/listings")
    public List<ServiceListingResponse> getApprovedListings() {

        return listingService.getApprovedListings()
                .stream()
                .map(ServiceListingResponse::new)
                .toList();
    }
}
