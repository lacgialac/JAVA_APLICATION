package org.example.repository.impl;

import org.example.repository.UserAccountRepository;
import org.springframework.stereotype.Repository;

@Repository
public class UserAccountRepositoryImpl implements UserAccountRepository {

    @Override
    public double getBalance(String username) {
        return 5000; // giả lập
    }

    @Override
    public void deductBalance(String username, double amount) {
        System.out.println("Đã trừ " + amount + " từ tài khoản " + username);
    }

}
