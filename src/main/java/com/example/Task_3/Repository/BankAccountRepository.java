package com.example.Task_3.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Task_3.Model.BankAccount;

public interface BankAccountRepository extends JpaRepository<BankAccount, Long> {
}