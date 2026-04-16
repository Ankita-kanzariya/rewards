package com.charterassignment.charterassignment.controller;

import com.charterassignment.charterassignment.model.RewardSummary;
import com.charterassignment.charterassignment.service.RewardService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST controller for retrieving reward summaries.
 */
@RestController
@RequestMapping("/api/v1/customers")
public class RewardController {

    private final RewardService rewardService;

    public RewardController(RewardService rewardService) {
        this.rewardService = rewardService;
    }

    /**
     * Retrieves reward summaries for all customers.
     *
     * @return a list of reward summaries
     */
    @GetMapping("/rewards")
    public ResponseEntity<List<RewardSummary>> getAllRewards() {
        List<RewardSummary> summaries = rewardService.getAllRewardSummaries();
        return ResponseEntity.ok(summaries);
    }

    /**
     * Retrieves the reward summary for a specific customer.
     *
     * @param customerId the customer's ID
     * @return the reward summary for the given customer
     */
    @GetMapping("/{customerId}/rewards")
    public ResponseEntity<RewardSummary> getRewardsByCustomerId(@PathVariable String customerId) {
        RewardSummary summary = rewardService.getRewardSummary(customerId);
        return ResponseEntity.ok(summary);
    }
}
