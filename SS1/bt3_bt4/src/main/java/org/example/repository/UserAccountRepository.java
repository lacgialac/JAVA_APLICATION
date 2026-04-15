package org.example.repository;

public interface UserAccountRepository {
    double getBalance(String useName);
    void deductBalance(String username, double amount);

}
