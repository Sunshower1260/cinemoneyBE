package com.example.cinemoneyBE.domain.model;

import com.example.cinemoneyBE.domain.enums.TransactionType;
import com.example.cinemoneyBE.domain.exception.InsufficientBalanceException;
import com.example.cinemoneyBE.domain.exception.InvalidAmountException;
import com.example.cinemoneyBE.domain.exception.WalletLockedException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class WalletTest {

    @Test
    void deposit_validAmount_updatesBalanceAndCreatesTransaction() {
        Wallet wallet = Wallet.createForNewUser(UUID.randomUUID());

        WalletTransaction tx = wallet.deposit(new BigDecimal("500000"), "Nạp tiền test");

        assertThat(wallet.getBalance()).isEqualByComparingTo("500000");
        assertThat(tx.type()).isEqualTo(TransactionType.DEPOSIT);
        assertThat(tx.balanceAfter()).isEqualByComparingTo("500000");
    }

    @Test
    void deposit_nonPositiveAmount_throwsInvalidAmountException() {
        Wallet wallet = Wallet.createForNewUser(UUID.randomUUID());

        assertThatThrownBy(() -> wallet.deposit(new BigDecimal("-1000"), "Nạp âm"))
                .isInstanceOf(InvalidAmountException.class);
    }

    @Test
    void debit_exceedingBalance_throwsInsufficientBalanceException() {
        Wallet wallet = Wallet.createForNewUser(UUID.randomUUID());
        wallet.deposit(new BigDecimal("100000"), "Nạp ban đầu");

        assertThatThrownBy(() -> wallet.debit(new BigDecimal("150000"), "BOOKING-1", "Mua vé"))
                .isInstanceOf(InsufficientBalanceException.class);
    }

    @Test
    void deposit_lockedWallet_throwsWalletLockedException() {
        Wallet wallet = Wallet.createForNewUser(UUID.randomUUID());
        wallet.lockWallet();

        assertThatThrownBy(() -> wallet.deposit(new BigDecimal("50000"), "Nạp khi bị khóa"))
                .isInstanceOf(WalletLockedException.class);
    }
}