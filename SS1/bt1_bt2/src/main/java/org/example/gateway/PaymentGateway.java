package org.example.gateway;

public interface PaymentGateway {
    default void pay(double amount) {

    }
}
