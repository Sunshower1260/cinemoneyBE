package com.example.cinemoneyBE.application.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record DepositCommand(
        UUID userId,
        BigDecimal amount,
        String description) {
}
