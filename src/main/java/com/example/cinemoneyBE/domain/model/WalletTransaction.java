package com.example.cinemoneyBE.domain.model;

import com.example.cinemoneyBE.domain.enums.TransactionType;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record WalletTransaction(
        UUID id,
        UUID walletId,
        TransactionType type,
        BigDecimal amount,
        BigDecimal balanceAfter,
        String referenceId,
        String description,
        Instant createdAt) {
    public static WalletTransaction create(
            UUID walletId,
            TransactionType type,
            BigDecimal amount,
            BigDecimal balanceAfter,
            String referenceId,
            String description) {
        return new WalletTransaction(
                UUID.randomUUID(),
                walletId,
                type,
                amount,
                balanceAfter,
                referenceId,
                description,
                Instant.now());
    }
}
