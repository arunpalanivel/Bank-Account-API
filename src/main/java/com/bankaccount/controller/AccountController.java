package com.bankaccount.controller;

import com.bankaccount.entity.Account;
import com.bankaccount.service.AccountService;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
    private final AccountService accountService;

    public AccountController(AccountService accountService){
        this.accountService = accountService;
    }

    //CREATE ACCOUNT
    @PostMapping
    public Account createAccount(@RequestParam String holderName,
    @RequestParam BigDecimal initialBalance){
        return accountService.createAccount(holderName, initialBalance);
    }

    @GetMapping("/{accountNumber}")
    public Account getAccount(@PathVariable String accountNumber) {
        return accountService.getAccountByNumber(accountNumber);
    }
}

