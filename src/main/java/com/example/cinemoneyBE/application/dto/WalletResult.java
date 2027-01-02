package com.example.cinemoneyBE.application.dto;

import java.math.BigDecimal;
import java.util.UUID;
import java.time.Instant;

import com.example.cinemoneyBE.domain.enums.WalletStatus;

public record WalletResult(
        UUID id,
        UUID userId,
        BigDecimal balance,
        WalletStatus status,
        Instant updatedAt) {
}
