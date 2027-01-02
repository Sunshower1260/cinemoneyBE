package com.example.cinemoneyBE.application.service;

import com.example.cinemoneyBE.application.dto.DepositCommand;
import com.example.cinemoneyBE.application.dto.WalletResult;
import com.example.cinemoneyBE.application.port.in.DepositWalletUseCase;
import com.example.cinemoneyBE.application.port.out.WalletRepositoryPort;
import com.example.cinemoneyBE.domain.model.Wallet;
import com.example.cinemoneyBE.domain.model.WalletTransaction;

import jakarta.transaction.Transactional;

public class DepositWalletService implements DepositWalletUseCase {

    private final WalletRepositoryPort walletRepositoryPort;

    public DepositWalletService(WalletRepositoryPort walletRepositoryPort) {
        this.walletRepositoryPort = walletRepositoryPort;
    }

    @Override
    @Transactional
    public WalletResult deposit(DepositCommand command) {
        Wallet wallet = walletRepositoryPort.findByUserId(command.userId())
                .orElseGet(() -> Wallet.createForNewUser(command.userId()));

        WalletTransaction transaction = wallet.deposit(command.amount(), command.description());

        Wallet savedWallet = walletRepositoryPort.save(wallet);
        walletRepositoryPort.saveWalletTransaction(transaction);

        return toWalletResult(savedWallet);
    }

    private WalletResult toWalletResult(Wallet wallet) {
        return new WalletResult(
                wallet.getId(),
                wallet.getUserId(),
                wallet.getBalance(),
                wallet.getStatus(),
                wallet.getUpdatedAt());
    }
}
