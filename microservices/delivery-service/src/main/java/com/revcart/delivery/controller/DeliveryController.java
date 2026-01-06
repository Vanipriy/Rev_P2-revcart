package com.revcart.delivery.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.revcart.delivery.exception.DeliveryNotFoundException;
import com.revcart.delivery.exception.InvalidDeliveryStatusException;
import com.revcart.delivery.model.Delivery;
import com.revcart.delivery.service.DeliveryService;

@RestController
@RequestMapping("/delivery")
@CrossOrigin(origins = "*")
public class DeliveryController {
    
    @Autowired
    private DeliveryService deliveryService;
    
    @PostMapping("/assign")
    public ResponseEntity<Delivery> assignDelivery(@RequestBody Delivery delivery) {
            if (delivery.getOrderId() == null || delivery.getDeliveryAgentId() == null) {
            throw new InvalidDeliveryStatusException("Order ID and Agent ID are required");
        }
        return ResponseEntity.ok(deliveryService.assignDelivery(delivery));
    }
    
    @PatchMapping("/{id}/status")
    public ResponseEntity<Delivery> updateStatus(
            @PathVariable Long id,
            @RequestParam Delivery.DeliveryStatus status) {
        Delivery delivery = deliveryService.updateStatus(id, status);
        if (delivery == null) {
            throw new DeliveryNotFoundException("Delivery not found with id: " + id);
        }
        return ResponseEntity.ok(delivery);
    }
    
    @GetMapping("/agent/{agentId}")
    public ResponseEntity<List<Delivery>> getDeliveriesByAgent(@PathVariable Long agentId) {
        return ResponseEntity.ok(deliveryService.getDeliveriesByAgent(agentId));
    }
    
    @GetMapping("/order/{orderId}")
    public ResponseEntity<List<Delivery>> getDeliveriesByOrder(@PathVariable Long orderId) {
        return ResponseEntity.ok(deliveryService.getDeliveriesByOrder(orderId));
    }
    
    @GetMapping("/all")
    public ResponseEntity<List<Delivery>> getAllDeliveries() {
        return ResponseEntity.ok(deliveryService.getAllDeliveries());
    }
    
    @PutMapping("/{deliveryId}/reassign/{agentId}")
    public ResponseEntity<Delivery> reassignAgent(
            @PathVariable Long deliveryId,
            @PathVariable Long agentId) {
        return ResponseEntity.ok(deliveryService.reassignAgent(deliveryId, agentId));
    }
}
