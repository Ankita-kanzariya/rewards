package com.charterassignment.charterassignment.service;

import com.charterassignment.charterassignment.exception.CustomerNotFoundException;
import com.charterassignment.charterassignment.model.RewardSummary;
import com.charterassignment.charterassignment.model.Transaction;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Implementation of the {@link RewardService}.
 * Contains the core logic for calculating reward points and aggregating transactions.
 */
@Service
public class RewardServiceImpl implements RewardService {

    private final List<Transaction> mockTransactions = new ArrayList<>();

    /**
     * Constructs a new {@link RewardServiceImpl} and initializes it with mock data.
     */
    public RewardServiceImpl() {
        initializeMockData();
    }

    /**
     * Initializes mock transaction data for three customers over a three-month period.
     */
    private void initializeMockData() {
        LocalDate[] dates = {
                LocalDate.now().minusMonths(2),
                LocalDate.now().minusMonths(1),
                LocalDate.now()
        };

        // Customer 1: CUST01
        addTransaction("CUST01", dates[0], 120); // 90 points
        addTransaction("CUST01", dates[0], 80);  // 30 points -> 120 pts for Month 1
        addTransaction("CUST01", dates[1], 150); // 150 points
        addTransaction("CUST01", dates[1], 50);  // 0 points -> 150 pts for Month 2
        addTransaction("CUST01", dates[2], 200); // 250 points -> 250 pts for Month 3
        addTransaction("CUST01", dates[2], 55);  // 5 points
        addTransaction("CUST01", dates[2], 65);  // 15 points
        addTransaction("CUST01", dates[2], 75);  // 25 points -> Total 515 pts

        // Customer 2: CUST02
        addTransaction("CUST02", dates[0], 40);  // 0 points -> 0 pts for Month 1
        addTransaction("CUST02", dates[1], 100); // 50 points
        addTransaction("CUST02", dates[1], 60);  // 10 points -> 60 pts for Month 2
        addTransaction("CUST02", dates[2], 90);  // 40 points
        addTransaction("CUST02", dates[2], 95);  // 45 points -> Total 145 pts

        // Customer 3: CUST03
        addTransaction("CUST03", dates[0], 300); // 450 points
        addTransaction("CUST03", dates[0], 500); // 850 points -> 1300 pts for Month 1
        addTransaction("CUST03", dates[1], 10);  // 0 points -> 0 pts for Month 2
        addTransaction("CUST03", dates[2], 110); // 70 points
        addTransaction("CUST03", dates[2], 55);  // 5 points -> 75 pts for Month 3
    }

    /**
     * Helper method to add a mock transaction.
     *
     * @param customerId the customer's ID
     * @param date       the transaction date
     * @param amount     the transaction amount
     */
    private void addTransaction(String customerId, LocalDate date, double amount) {
        mockTransactions.add(new Transaction(
                UUID.randomUUID().toString(),
                customerId,
                date,
                BigDecimal.valueOf(amount)
        ));
    }

    /**
     * Calculates reward points based on the transaction amount.
     * Rule: 2 points for every dollar over $100, 1 point for every dollar between $50 and $100.
     *
     * @param amount the transaction amount
     * @return the calculated points
     * @throws IllegalArgumentException if the transaction amount is negative
     */
    protected int calculatePoints(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Transaction amount cannot be negative");
        }

        double amountDouble = amount.doubleValue();
        int points = 0;

        points += Math.max(0, (int) (amountDouble - 100)) * 2;
        points += Math.max(0, Math.min((int) amountDouble, 100) - 50); // Removed redundant * 1

        return points;
    }

    /**
     * Retrieves the reward summary for a specific customer.
     *
     * @param customerId the customer's ID
     * @return the {@link RewardSummary} for the given customer
     * @throws CustomerNotFoundException if no transactions are found for the customer
     */
    @Override
    public RewardSummary getRewardSummary(String customerId) {
        List<Transaction> customerTransactions = mockTransactions.stream()
                .filter(t -> t.customerId().equals(customerId))
                .toList();

        if (customerTransactions.isEmpty()) {
            throw new CustomerNotFoundException("Customer not found with ID: " + customerId);
        }

        return calculateSummary(customerId, customerTransactions);
    }

    /**
     * Retrieves the reward summary for all customers.
     *
     * @return a list of {@link RewardSummary} objects for all customers
     */
    @Override
    public List<RewardSummary> getAllRewardSummaries() {
        Map<String, List<Transaction>> transactionsByCustomer = mockTransactions.stream()
                .collect(Collectors.groupingBy(Transaction::customerId));

        return transactionsByCustomer.entrySet().stream()
                .map(entry -> calculateSummary(entry.getKey(), entry.getValue()))
                .collect(Collectors.toList());
    }

    /**
     * Aggregates transactions into a {@link RewardSummary}.
     *
     * @param customerId   the customer's ID
     * @param transactions the list of transactions to aggregate
     * @return the calculated {@link RewardSummary}
     */
    private RewardSummary calculateSummary(String customerId, List<Transaction> transactions) {
        Map<Month, Integer> monthlyPoints = transactions.stream()
                .collect(Collectors.groupingBy(
                        t -> t.transactionDate().getMonth(),
                        Collectors.summingInt(t -> calculatePoints(t.amount()))
                ));

        int totalPoints = monthlyPoints.values().stream().mapToInt(Integer::intValue).sum();

        return new RewardSummary(customerId, monthlyPoints, totalPoints);
    }
}
