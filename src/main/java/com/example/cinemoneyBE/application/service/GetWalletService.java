package com.example.cinemoneyBE.application.service;

import com.example.cinemoneyBE.application.dto.WalletResult;
import com.example.cinemoneyBE.application.dto.WalletTransactionResult;
import com.example.cinemoneyBE.application.port.in.GetWalletUseCase;
import com.example.cinemoneyBE.application.port.out.WalletRepositoryPort;
import com.example.cinemoneyBE.domain.model.Wallet;
import com.example.cinemoneyBE.domain.model.WalletTransaction;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class GetWalletService implements GetWalletUseCase {

    private final WalletRepositoryPort walletRepositoryPort;

    public GetWalletService(WalletRepositoryPort walletRepositoryPort) {
        this.walletRepositoryPort = walletRepositoryPort;
    }

    @Override
    @Transactional
    public WalletResult getOrCreateWallet(UUID userId) {
        Wallet wallet = walletRepositoryPort.findByUserId(userId)
                .orElseGet(() -> walletRepositoryPort.save(Wallet.createForNewUser(userId)));

        return new WalletResult(
                wallet.getId(),
                wallet.getUserId(),
                wallet.getBalance(),
                wallet.getStatus(),
                wallet.getUpdatedAt());
    }

    @Override
    @Transactional(readOnly = true)
    public List<WalletTransactionResult> getTransactions(UUID userId) {
        return walletRepositoryPort.findByUserId(userId)
                .map(wallet -> walletRepositoryPort.findTransactionsByWalletId(wallet.getId())
                        .stream()
                        .map(this::toTransactionResult)
                        .toList())
                .orElse(List.of());
    }

    private WalletTransactionResult toTransactionResult(WalletTransaction tx) {
        return new WalletTransactionResult(
                tx.id(),
                tx.type(),
                tx.amount(),
                tx.balanceAfter(),
                tx.referenceId(),
                tx.description(),
                tx.createdAt());
    }
}