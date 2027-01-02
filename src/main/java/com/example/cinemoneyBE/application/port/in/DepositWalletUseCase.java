package com.example.cinemoneyBE.application.port.in;

import com.example.cinemoneyBE.application.dto.DepositCommand;
import com.example.cinemoneyBE.application.dto.WalletResult;

public interface DepositWalletUseCase {
    public WalletResult deposit(DepositCommand command);
}
