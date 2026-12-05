package com.example.Task_3.Service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.example.Task_3.DAO.BankAccountDAO;
import com.example.Task_3.Model.BankAccount;

@Service
public class BankAccountServices {
    public final BankAccountDAO dao;

    BankAccountServices(BankAccountDAO dao) {
        this.dao = dao;
    }

    public BankAccount saveAcc(BankAccount account) {
        return dao.saveAccount(account);
    }

    public List<BankAccount> getAllAcc() {
        return dao.getAllAccounts();
    }

    public BankAccount getAccById(Long id) {
        return dao.getAccountById(id);
    }

    public BankAccount updateAcc(Long id, BankAccount account) {
        return dao.updateAccount(id, account);
    }

    public void deleteAccById(Long id) {
        dao.deleteAccountById(id);
    }
}