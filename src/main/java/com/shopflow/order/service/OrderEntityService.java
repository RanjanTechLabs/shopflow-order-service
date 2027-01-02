package com.shopflow.order.service;

import java.util.List;

import com.shopflow.order.client.InventoryClient;
import com.shopflow.order.client.PaymentClient;
import org.springframework.stereotype.Service;
import com.shopflow.order.entity.OrderEntity;
import com.shopflow.order.repository.OrderEntityRepository;

@Service
public class OrderEntityService {

    private final OrderEntityRepository repository;
    private final InventoryClient inventoryClient;
    private final PaymentClient paymentClient;

    public OrderEntityService(
            OrderEntityRepository repository,
            InventoryClient inventoryClient,
            PaymentClient paymentClient) {
        this.repository = repository;
        this.inventoryClient = inventoryClient;
        this.paymentClient = paymentClient;
    }

    public List<OrderEntity> findAll() {
        return repository.findAll();
    }

    public OrderEntity findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("OrderEntity not found: " + id));
    }


    public OrderEntity create(OrderEntity entity) {

        entity.setStatus("PENDING");
        OrderEntity savedOrder = repository.save(entity);

        boolean stockReserved = false;

        try {
            // Step 1: Reserve inventory
            inventoryClient.reserveStock(
                    savedOrder.getProductId(),
                    savedOrder.getQuantity()
            );

            stockReserved = true;

            // Step 2: Process payment (waits 5 seconds)
            PaymentClient.PaymentRequest request =
                    new PaymentClient.PaymentRequest();

            request.setOrderId(savedOrder.getId());
            request.setAmount(savedOrder.getTotalAmount());

            PaymentClient.PaymentResponse response =
                    paymentClient.processPayment(request);

            // Step 3: Check payment result
            if (!"SUCCESS".equalsIgnoreCase(response.getStatus())) {
                throw new RuntimeException("Payment failed");
            }

            // Step 4: Confirm inventory
            inventoryClient.confirmReservation(
                    savedOrder.getProductId(),
                    savedOrder.getQuantity()
            );

            savedOrder.setStatus("CONFIRMED");

        } catch (Exception e) {

            // Release stock if it was reserved
            if (stockReserved) {
                try {
                    inventoryClient.releaseReservation(
                            savedOrder.getProductId(),
                            savedOrder.getQuantity()
                    );
                } catch (Exception releaseError) {
                    e.addSuppressed(releaseError);
                }
            }

            savedOrder.setStatus("REJECTED");
        }

        return repository.save(savedOrder);
    }


    public OrderEntity update(Long id, OrderEntity entity) {
        findById(id);
        entity.setId(id);
        return repository.save(entity);
    }

    public void delete(Long id) {
        findById(id);
        repository.deleteById(id);
    }
}
