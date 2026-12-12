package com.virasat.backend.controller;

import com.virasat.backend.dto.ReviewResponse;
import com.virasat.backend.service.ReviewService;
import java.util.List;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/provider/reviews")
public class ProviderReviewController {

    private final ReviewService reviewService;

    public ProviderReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    // Get reviews received by the logged-in provider
    @GetMapping
    public List<ReviewResponse> getProviderReviews(
            Authentication authentication) {

        return reviewService.getProviderReviews(
                authentication.getName());
    }
}