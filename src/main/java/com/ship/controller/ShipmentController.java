package com.ship.controller;


import com.ship.entity.Shipment;
import com.ship.repository.ShipmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shipments")
@CrossOrigin(origins = "http://localhost:4200")
public class ShipmentController {
    
    @Autowired
    private ShipmentRepository shipmentRepository;
    
    @GetMapping
    public List<Shipment> getAllShipments() {
        return shipmentRepository.findAll();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Shipment> getShipmentById(@PathVariable Long id) {
        return shipmentRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public Shipment createShipment(@RequestBody Shipment shipment) {
        return shipmentRepository.save(shipment);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Shipment> updateShipment(@PathVariable Long id, 
                                                   @RequestBody Shipment shipmentDetails) {
        return shipmentRepository.findById(id)
                .map(shipment -> {
                    shipment.setOrigin(shipmentDetails.getOrigin());
                    shipment.setDestination(shipmentDetails.getDestination());
                    shipment.setWeight(shipmentDetails.getWeight());
                    shipment.setStatus(shipmentDetails.getStatus());
                    shipment.setEstimatedDelivery(shipmentDetails.getEstimatedDelivery());
                    return ResponseEntity.ok(shipmentRepository.save(shipment));
                })
                .orElse(ResponseEntity.notFound().build());
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteShipment(@PathVariable Long id) {
        return shipmentRepository.findById(id)
                .map(shipment -> {
                    shipmentRepository.delete(shipment);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}