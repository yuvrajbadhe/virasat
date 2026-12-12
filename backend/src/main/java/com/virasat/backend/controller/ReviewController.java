package com.virasat.backend.controller;

import com.virasat.backend.dto.ReviewRequest;
import com.virasat.backend.dto.ReviewResponse;
import com.virasat.backend.service.ReviewService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    // Submit a review
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ReviewResponse createReview(
            Authentication authentication,
            @Valid @RequestBody ReviewRequest request) {

        return reviewService.createReview(
                authentication.getName(), request);
    }

    // Get reviews written by the logged-in tourist
    @GetMapping("/my")
    public List<ReviewResponse> getMyReviews(
            Authentication authentication) {

        return reviewService.getMyReviews(authentication.getName());
    }

    // Get reviews for a particular service listing
    @GetMapping("/listing/{listingId}")
    public List<ReviewResponse> getListingReviews(
            @PathVariable Long listingId) {

        return reviewService.getListingReviews(listingId);
    }
}