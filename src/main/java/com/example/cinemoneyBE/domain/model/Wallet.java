package com.example.cinemoneyBE.domain.model;

import com.example.cinemoneyBE.domain.enums.TransactionType;
import com.example.cinemoneyBE.domain.enums.WalletStatus;
import com.example.cinemoneyBE.domain.exception.InsufficientBalanceException;
import com.example.cinemoneyBE.domain.exception.InvalidAmountException;
import com.example.cinemoneyBE.domain.exception.WalletLockedException;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public class Wallet {
    private final UUID id;
    private final UUID userId;
    private BigDecimal balance;
    private WalletStatus status;
    private final Long version;
    private final Instant createdAt;
    private Instant updatedAt;

    private Wallet(
            UUID id,
            UUID userId,
            BigDecimal balance,
            WalletStatus status,
            Long version,
            Instant createdAt,
            Instant updatedAt) {
        this.id = id;
        this.userId = userId;
        this.balance = balance;
        this.status = status;
        this.version = version;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public static Wallet createForNewUser(UUID userId) {
        Instant timeNow = Instant.now();
        return new Wallet(UUID.randomUUID(), userId, BigDecimal.ZERO, WalletStatus.ACTIVE, null, timeNow, timeNow);
    }

    public static Wallet rehydrate(
            UUID id, UUID userId, BigDecimal balance, WalletStatus status,
            Long version, Instant createdAt, Instant updatedAt) {
        return new Wallet(id, userId, balance, status, version, createdAt, updatedAt);
    }

    public WalletTransaction deposit(BigDecimal amount, String description) {
        isActive();
        validateWalletPositiveAmount(amount);

        this.balance = this.balance.add(amount);
        this.updatedAt = Instant.now();

        return WalletTransaction.create(this.id, TransactionType.DEPOSIT, amount, this.balance, null, description);
    }

    public WalletTransaction debit(BigDecimal amount, String bookingId, String description) {
        isActive();
        validateWalletPositiveAmount(amount);

        if (this.balance.compareTo(amount) < 0) {
            throw new InsufficientBalanceException();
        }

        this.balance = this.balance.subtract(amount);
        this.updatedAt = Instant.now();

        return WalletTransaction.create(this.id, TransactionType.PAYMENT, amount, this.balance, bookingId, description);
    }

    public void lockWallet() {
        this.status = WalletStatus.LOCKED;
        this.updatedAt = Instant.now();
    }

    private void isActive() {
        if (this.status != WalletStatus.ACTIVE) {
            throw new WalletLockedException();
        }
    }

    private void validateWalletPositiveAmount(BigDecimal amount) {
        if (amount != null && amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException("Số tiền giao dịch không hợp lệ");
        }
    }

    public UUID getId() {
        return id;
    }

    public UUID getUserId() {
        return userId;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public WalletStatus getStatus() {
        return status;
    }

    public Long getVersion() {
        return version;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
