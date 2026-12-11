
package com.showcase.inventory;

public record InventoryResponse(
        String productId,
        int requestedQuantity,
        int availableQuantity,
        boolean available
) {
}
