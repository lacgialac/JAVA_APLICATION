package org.example.gateway;

import org.springframework.stereotype.Component;

@Component
public class ZaloPayPaymentGateway implements PaymentGateway {
    @Override
    public void pay(double amount) {
        System.out.println("Thanh toán qua ZaloPay: " + amount);
    }
}