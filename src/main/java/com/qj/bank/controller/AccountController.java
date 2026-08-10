package com.qj.bank.controller;

import com.qj.bank.dto.AccountDtos.AccountResponse;
import com.qj.bank.dto.AccountDtos.CreateAccountRequest;
import com.qj.bank.dto.AccountDtos.MoneyRequest;
import com.qj.bank.dto.AccountDtos.TransactionResponse;
import com.qj.bank.dto.AccountDtos.TransferRequest;
import com.qj.bank.service.AccountService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@SecurityRequirement(name = "bearerAuth")
@RestController
@RequestMapping("/api/accounts")
public class AccountController {
    private final AccountService accounts;

    public AccountController(AccountService accounts) {
        this.accounts = accounts;
    }

    @PostMapping
    public AccountResponse create(@Valid @RequestBody CreateAccountRequest request) {
        return accounts.create(request);
    }

    @GetMapping
    public List<AccountResponse> myAccounts() {
        return accounts.myAccounts();
    }

    @PostMapping("/{id}/deposit")
    public AccountResponse deposit(@PathVariable Long id, @Valid @RequestBody MoneyRequest request) {
        return accounts.deposit(id, request);
    }

    @PostMapping("/{id}/withdraw")
    public AccountResponse withdraw(@PathVariable Long id, @Valid @RequestBody MoneyRequest request) {
        return accounts.withdraw(id, request);
    }

    @PostMapping("/transfer")
    public Map<String, String> transfer(@Valid @RequestBody TransferRequest request) {
        accounts.transfer(request);
        return Map.of("message", "Transfer completed successfully");
    }

    @GetMapping("/{id}/transactions")
    public List<TransactionResponse> transactions(@PathVariable Long id) {
        return accounts.transactions(id);
    }
}
