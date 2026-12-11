
package com.showcase.inventory;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("UP");
    }

    @GetMapping("/api/inventory/{productId}")
    public ResponseEntity<InventoryResponse> checkAvailability(
            @PathVariable String productId,
            @RequestParam(defaultValue = "1") int quantity
    ) {

        if (quantity <= 0) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(
                inventoryService.checkAvailability(productId, quantity)
        );
    }
}
