package com.example.cinemoneyBE.domain.exception;

public class WalletLockedException extends DomainException {
    public WalletLockedException(){
        super("WALLET_LOCKED", "Ví hiện tại đang bị khóa và không thể thực hiện giao dịch, liên hệ CSKH để được tư vấn và hỗ trợ");
    }
}
