package com.charterassignment.charterassignment.model;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Represents a customer transaction.
 *
 * @param transactionId   the unique identifier for the transaction
 * @param customerId      the unique identifier for the customer
 * @param transactionDate the date the transaction occurred
 * @param amount          the total amount of the transaction
 */
public record Transaction(
        String transactionId,
        String customerId,
        LocalDate transactionDate,
        BigDecimal amount
) {
}
