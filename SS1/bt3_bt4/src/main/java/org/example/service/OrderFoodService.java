package org.example.service;

import org.example.repository.InventoryRepository;
import org.example.repository.UserAccountRepository;
import org.springframework.stereotype.Service;

@Service
public class OrderFoodService {
    private final InventoryRepository inventoryRepository;
    private final UserAccountRepository userAccountRepository;

    public OrderFoodService(InventoryRepository inventoryRepository, UserAccountRepository userAccountRepository){
        this.inventoryRepository=inventoryRepository;
        this.userAccountRepository=userAccountRepository;
    }

    public void oderFood(String userName, String foodName, Double price){

        int stock=inventoryRepository.getStock(foodName);
        if(stock<=0){
            throw new RuntimeException("món này hết hàng rồi: "+ foodName);
        }

        double balance=userAccountRepository.getBalance(userName);
        if(balance<price){
            throw new RuntimeException("số tiền trong ví không đủ trả");
        }

        userAccountRepository.deductBalance(userName, price);
        System.out.println("đặt món thành công");
    }

}
