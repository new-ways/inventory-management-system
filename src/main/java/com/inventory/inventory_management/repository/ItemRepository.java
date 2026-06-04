package com.inventory.inventory_management.repository;

import com.inventory.inventory_management.entity.InventoryItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ItemRepository extends JpaRepository<InventoryItem, Long> {
}