package com.qj.bank.dto;

import com.qj.bank.entity.AccountType;
import com.qj.bank.entity.TransactionType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.Instant;

public final class AccountDtos {
    private AccountDtos() {}

    public record CreateAccountRequest(@NotNull AccountType accountType) {}

    public record MoneyRequest(
            @NotNull @DecimalMin(value = "0.01") BigDecimal amount,
            String description
    ) {}

    public record TransferRequest(
            @NotNull Long fromAccountId,
            @NotNull Long toAccountId,
            @NotNull @DecimalMin(value = "0.01") BigDecimal amount,
            String description
    ) {}

    public record AccountResponse(
            Long id,
            String accountNumber,
            AccountType accountType,
            BigDecimal balance
    ) {}

    public record TransactionResponse(
            Long id,
            TransactionType type,
            BigDecimal amount,
            String description,
            Instant createdAt
    ) {}
}
