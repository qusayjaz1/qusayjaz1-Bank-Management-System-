package com.qj.bank.service;

import com.qj.bank.dto.AccountDtos.AccountResponse;
import com.qj.bank.dto.AccountDtos.CreateAccountRequest;
import com.qj.bank.dto.AccountDtos.MoneyRequest;
import com.qj.bank.dto.AccountDtos.TransactionResponse;
import com.qj.bank.dto.AccountDtos.TransferRequest;
import com.qj.bank.entity.BankAccount;
import com.qj.bank.entity.Transaction;
import com.qj.bank.entity.TransactionType;
import com.qj.bank.entity.User;
import com.qj.bank.exception.ApiException;
import com.qj.bank.repository.BankAccountRepository;
import com.qj.bank.repository.TransactionRepository;
import com.qj.bank.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
public class AccountService {
    private final UserRepository users;
    private final BankAccountRepository accounts;
    private final TransactionRepository transactions;

    public AccountService(
            UserRepository users,
            BankAccountRepository accounts,
            TransactionRepository transactions
    ) {
        this.users = users;
        this.accounts = accounts;
        this.transactions = transactions;
    }

    public User currentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return users.findByEmail(email)
                .orElseThrow(() -> new ApiException("User not found"));
    }

    public AccountResponse create(CreateAccountRequest request) {
        BankAccount account = new BankAccount();
        account.setOwner(currentUser());
        account.setAccountType(request.accountType());
        account.setAccountNumber("ACC-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        accounts.save(account);
        return toDto(account);
    }

    public List<AccountResponse> myAccounts() {
        return accounts.findByOwner(currentUser()).stream().map(this::toDto).toList();
    }

    @Transactional
    public AccountResponse deposit(Long id, MoneyRequest request) {
        BankAccount account = getOwned(id);
        account.setBalance(account.getBalance().add(request.amount()));
        accounts.save(account);
        saveTransaction(account, TransactionType.DEPOSIT, request.amount(), request.description());
        return toDto(account);
    }

    @Transactional
    public AccountResponse withdraw(Long id, MoneyRequest request) {
        BankAccount account = getOwned(id);
        if (account.getBalance().compareTo(request.amount()) < 0) {
            throw new ApiException("Insufficient funds");
        }

        account.setBalance(account.getBalance().subtract(request.amount()));
        accounts.save(account);
        saveTransaction(account, TransactionType.WITHDRAW, request.amount(), request.description());
        return toDto(account);
    }

    @Transactional
    public void transfer(TransferRequest request) {
        User user = currentUser();
        BankAccount from = accounts.findByIdAndOwner(request.fromAccountId(), user)
                .orElseThrow(() -> new ApiException("Source account not found"));
        BankAccount to = accounts.findById(request.toAccountId())
                .orElseThrow(() -> new ApiException("Target account not found"));

        if (from.getId().equals(to.getId())) {
            throw new ApiException("Cannot transfer to same account");
        }
        if (from.getBalance().compareTo(request.amount()) < 0) {
            throw new ApiException("Insufficient funds");
        }

        from.setBalance(from.getBalance().subtract(request.amount()));
        to.setBalance(to.getBalance().add(request.amount()));
        accounts.save(from);
        accounts.save(to);

        saveTransaction(from, TransactionType.TRANSFER_OUT, request.amount(), request.description());
        saveTransaction(to, TransactionType.TRANSFER_IN, request.amount(), request.description());
    }

    public List<TransactionResponse> transactions(Long id) {
        BankAccount account = getOwned(id);
        return transactions.findByAccountOrderByCreatedAtDesc(account)
                .stream()
                .map(transaction -> new TransactionResponse(
                        transaction.getId(),
                        transaction.getType(),
                        transaction.getAmount(),
                        transaction.getDescription(),
                        transaction.getCreatedAt()
                ))
                .toList();
    }

    private BankAccount getOwned(Long id) {
        return accounts.findByIdAndOwner(id, currentUser())
                .orElseThrow(() -> new ApiException("Account not found"));
    }

    private void saveTransaction(BankAccount account, TransactionType type, BigDecimal amount, String description) {
        Transaction transaction = new Transaction();
        transaction.setAccount(account);
        transaction.setType(type);
        transaction.setAmount(amount);
        transaction.setDescription(description == null || description.isBlank() ? type.name() : description.trim());
        transactions.save(transaction);
    }

    private AccountResponse toDto(BankAccount account) {
        return new AccountResponse(
                account.getId(),
                account.getAccountNumber(),
                account.getAccountType(),
                account.getBalance()
        );
    }
}
