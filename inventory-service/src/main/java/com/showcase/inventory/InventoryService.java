
package com.showcase.inventory;

import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class InventoryService {

    private final Map<String, Integer> inventory = Map.of(
            "P001", 100,
            "P002", 50,
            "P003", 25
    );

    public InventoryResponse checkAvailability(
            String productId,
            int quantity
    ) {

        int availableQuantity = inventory.getOrDefault(productId, 0);

        return new InventoryResponse(
                productId,
                quantity,
                availableQuantity,
                quantity > 0 && availableQuantity >= quantity
        );
    }
}
