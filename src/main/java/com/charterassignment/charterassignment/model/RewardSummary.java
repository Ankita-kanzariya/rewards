package com.charterassignment.charterassignment.model;

import java.time.Month;
import java.util.Map;

/**
 * Represents the reward summary for a customer.
 *
 * @param customerId    the unique identifier for the customer
 * @param monthlyPoints a map of the month to the points earned in that month
 * @param totalPoints   the total points earned by the customer across all months
 */
public record RewardSummary(
        String customerId,
        Map<Month, Integer> monthlyPoints,
        Integer totalPoints
) {
}
