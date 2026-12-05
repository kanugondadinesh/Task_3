package com.example.Task_3.DAO;

import java.util.List;
import org.springframework.stereotype.Component;
import com.example.Task_3.Model.BankAccount;
import com.example.Task_3.Repository.BankAccountRepository;

@Component
public class BankAccountDAO {
    private final BankAccountRepository repository;

    BankAccountDAO(BankAccountRepository repository) {
        this.repository = repository;
    }

    public BankAccount saveAccount(BankAccount account) {
        return repository.save(account);
    }

    public List<BankAccount> getAllAccounts() {
        return repository.findAll();
    }

    public BankAccount getAccountById(Long id) {
        return repository.findById(id).get();
    }

    public BankAccount updateAccount(Long id, BankAccount account) {
        BankAccount oldData = repository.findById(id).orElseThrow();
        oldData.setAccountHolderName(account.getAccountHolderName());
        oldData.setAccountNumber(account.getAccountNumber());
        oldData.setAccountType(account.getAccountType());
        oldData.setBranchName(account.getBranchName());
        oldData.setBalance(account.getBalance());
        oldData.setOpeningDate(account.getOpeningDate());
        return repository.save(oldData);
    }

    public void deleteAccountById(Long id) {
        repository.deleteById(id);
    }
}