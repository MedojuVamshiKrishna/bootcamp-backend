package com.ship.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ship.entity.Shipment;

public interface ShipmentRepository extends JpaRepository<Shipment, Long> {

}
