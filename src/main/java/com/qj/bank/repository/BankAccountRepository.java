package com.qj.bank.repository;

import com.qj.bank.entity.BankAccount;
import com.qj.bank.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BankAccountRepository extends JpaRepository<BankAccount, Long> {
    List<BankAccount> findByOwner(User owner);
    Optional<BankAccount> findByIdAndOwner(Long id, User owner);
}
