
package com.shopflow.order.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "inventory-service")
public interface InventoryClient {

    @PostMapping("/api/inventory/reserve/{productId}")
    void reserveStock(
            @PathVariable("productId") Long productId,
            @RequestParam("quantity") Integer quantity
    );

    @PostMapping("/api/inventory/confirm/{productId}")
    void confirmReservation(
            @PathVariable("productId") Long productId,
            @RequestParam("quantity") Integer quantity
    );

    @PostMapping("/api/inventory/release/{productId}")
    void releaseReservation(
            @PathVariable("productId") Long productId,
            @RequestParam("quantity") Integer quantity
    );
}
