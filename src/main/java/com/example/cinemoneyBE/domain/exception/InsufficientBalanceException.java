package com.example.cinemoneyBE.domain.exception;

public class InsufficientBalanceException extends DomainException {
    public InsufficientBalanceException(){
        super("INSUFFICIENT_BALANCE", "Số dư trong ví không đủ để thực hiện giao dịch, vui lòng kiểm tra lại số dư trong ví");
    }
}
