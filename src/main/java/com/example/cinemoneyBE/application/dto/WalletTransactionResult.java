package com.example.cinemoneyBE.application.dto;

import java.util.UUID;
import java.math.BigDecimal;
import java.time.Instant;

import com.example.cinemoneyBE.domain.enums.TransactionType;

public record WalletTransactionResult(
        UUID id,
        TransactionType type,
        BigDecimal amount,
        BigDecimal balanceAfter,
        String referenceId,
        String description,
        Instant createdAt) {
}
