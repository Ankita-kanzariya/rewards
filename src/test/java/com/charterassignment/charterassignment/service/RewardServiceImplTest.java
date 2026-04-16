package com.charterassignment.charterassignment.service;

import com.charterassignment.charterassignment.exception.CustomerNotFoundException;
import com.charterassignment.charterassignment.model.RewardSummary;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class RewardServiceImplTest {

    private final RewardServiceImpl rewardService = new RewardServiceImpl();

    @Test
    public void testCalculatePoints() {
        assertEquals(0, rewardService.calculatePoints(BigDecimal.valueOf(0))); // Zero amount
        assertEquals(0, rewardService.calculatePoints(BigDecimal.valueOf(49)));
        assertEquals(0, rewardService.calculatePoints(BigDecimal.valueOf(50)));
        assertEquals(1, rewardService.calculatePoints(BigDecimal.valueOf(51)));
        assertEquals(50, rewardService.calculatePoints(BigDecimal.valueOf(100)));
        assertEquals(90, rewardService.calculatePoints(BigDecimal.valueOf(120)));
    }

    @Test
    public void testCalculatePointsNegativeAmount() {
        assertThrows(IllegalArgumentException.class, () -> {
            rewardService.calculatePoints(BigDecimal.valueOf(-10));
        });
    }

    @Test
    public void testCalculatePointsNullAmount() {
        assertThrows(IllegalArgumentException.class, () -> {
            rewardService.calculatePoints(null);
        });
    }

    @Test
    public void testGetRewardSummaryForExistingCustomer() {
        RewardSummary summary = rewardService.getRewardSummary("CUST01");
        assertNotNull(summary);
        assertEquals("CUST01", summary.customerId());
        assertTrue(summary.totalPoints() > 0);
        assertFalse(summary.monthlyPoints().isEmpty());
    }

    @Test
    public void testGetRewardSummaryForNonExistingCustomer() {
        assertThrows(CustomerNotFoundException.class, () -> {
            rewardService.getRewardSummary("INVALID_CUSTOMER");
        });
    }

    @Test
    public void testGetAllRewardSummaries() {
        List<RewardSummary> summaries = rewardService.getAllRewardSummaries();
        assertNotNull(summaries);
        assertFalse(summaries.isEmpty());
        assertTrue(summaries.size() >= 3); // Based on our mock data
    }
}
