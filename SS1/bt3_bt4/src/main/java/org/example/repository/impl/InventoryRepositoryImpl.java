package org.example.repository.impl;

import org.example.repository.InventoryRepository;
import org.springframework.stereotype.Repository;

@Repository
public class InventoryRepositoryImpl implements InventoryRepository {

    @Override
    public int getStock(String foodName){
        if (foodName.equals("Mì xào bò")) {
            return 0; // 🔥 bẫy dữ liệu
        }
        return 10;    }

}
