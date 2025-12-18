package com.bankaccount.service;

import com.bankaccount.entity.Account;
import java.math.BigDecimal;

public interface AccountService {

    Account createAccount(String holderName, BigDecimal initialBalance);

    Account getAccountByNumber(String accountNumber);
}
