package com.example.Task_3.Controller;

import java.util.List;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.Task_3.Model.BankAccount;
import com.example.Task_3.Service.BankAccountServices;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/accounts")
public class BankAccountController {
    public final BankAccountServices services;

    BankAccountController(BankAccountServices services) {
        this.services = services;
    }

    @PostMapping
    public BankAccount createAccount(@RequestBody BankAccount account) {
        return services.saveAcc(account);
    }

    @GetMapping
    public List<BankAccount> getAllAccounts() {
        return services.getAllAcc();
    }

    @GetMapping("/{id}")
    public BankAccount getAccountById(@PathVariable("id") Long id) {
        return services.getAccById(id);
    }

    @PutMapping("/{id}")
    public BankAccount updateAccount(@PathVariable("id") Long id, @RequestBody BankAccount account) {
        return services.updateAcc(id, account);
    }

    @DeleteMapping("/{id}")
    public void deleteAccount(@PathVariable("id") Long id) {
        services.deleteAccById(id);
    }
}