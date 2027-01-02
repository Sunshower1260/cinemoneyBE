package com.example.cinemoneyBE.application.port.out;

import com.example.cinemoneyBE.domain.model.Wallet;
import com.example.cinemoneyBE.domain.model.WalletTransaction;

import java.util.Optional;
import java.util.UUID;
import java.util.List;

public interface WalletRepositoryPort {
    Optional<Wallet> findByUserId(UUID userId);
    Wallet save(Wallet wallet);
    WalletTransaction saveWalletTransaction(WalletTransaction transaction);
    List<WalletTransaction> findTransactionsByWalletId(UUID walletId);
}
