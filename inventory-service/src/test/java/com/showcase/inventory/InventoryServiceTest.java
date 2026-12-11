
package com.showcase.inventory;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InventoryServiceTest {

    private InventoryService inventoryService;

    @BeforeEach
    void setUp() {
        inventoryService = new InventoryService();
    }

    @Test
    void shouldReturnAvailableWhenStockIsSufficient() {

        InventoryResponse response =
                inventoryService.checkAvailability("P001", 5);

        assertTrue(response.available());
        assertEquals(100, response.availableQuantity());
        assertEquals(5, response.requestedQuantity());
        assertEquals("P001", response.productId());
    }

    @Test
    void shouldReturnUnavailableWhenStockIsInsufficient() {

        InventoryResponse response =
                inventoryService.checkAvailability("P001", 150);

        assertFalse(response.available());
    }

    @Test
    void shouldReturnAvailableWhenQuantityMatchesStock() {

        InventoryResponse response =
                inventoryService.checkAvailability("P001", 100);

        assertTrue(response.available());
    }

    @Test
    void shouldReturnUnavailableForUnknownProduct() {

        InventoryResponse response =
                inventoryService.checkAvailability("UNKNOWN", 1);

        assertFalse(response.available());
        assertEquals(0, response.availableQuantity());
    }

    @Test
    void shouldRejectZeroQuantity() {

        InventoryResponse response =
                inventoryService.checkAvailability("P001", 0);

        assertFalse(response.available());
    }

    @Test
    void shouldRejectNegativeQuantity() {

        InventoryResponse response =
                inventoryService.checkAvailability("P001", -5);

        assertFalse(response.available());
    }
}
