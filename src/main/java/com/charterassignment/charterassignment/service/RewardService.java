package com.charterassignment.charterassignment.service;

import com.charterassignment.charterassignment.model.RewardSummary;

import java.util.List;

/**
 * Service for calculating reward points.
 */
public interface RewardService {

    /**
     * Retrieves the reward summary for a specific customer.
     *
     * @param customerId the customer's ID
     * @return the reward summary for the customer
     */
    RewardSummary getRewardSummary(String customerId);

    /**
     * Retrieves the reward summary for all customers.
     *
     * @return a list of reward summaries
     */
    List<RewardSummary> getAllRewardSummaries();
}
