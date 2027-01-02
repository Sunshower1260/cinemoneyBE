package com.example.cinemoneyBE.application.port.in;

import com.example.cinemoneyBE.application.dto.WalletResult;
import com.example.cinemoneyBE.application.dto.WalletTransactionResult;

import java.util.UUID;
import java.util.List;

public interface GetWalletUseCase {

    public WalletResult getOrCreateWallet(UUID userId);

    public List<WalletTransactionResult> getTransactions(UUID userId);
}
