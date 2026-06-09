package com.inventory.inventory_management.service;

import com.inventory.inventory_management.entity.InventoryItem;
import com.inventory.inventory_management.exception.ResourceNotFoundException;
import com.inventory.inventory_management.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ItemService {

    @Autowired
    private ItemRepository itemRepository;

    // Get all items
    public List<InventoryItem> getAllItems() {
        return itemRepository.findAll();
    }

    // Get item by ID — returns Optional (used in controller)
    public Optional<InventoryItem> getItemById(Long id) {
        return itemRepository.findById(id);
    }

    // Create new item
    public InventoryItem createItem(InventoryItem item) {
        return itemRepository.save(item);
    }

    // Update existing item
    public InventoryItem updateItem(Long id, InventoryItem updatedItem) {
        return itemRepository.findById(id).map(item -> {
            item.setItemName(updatedItem.getItemName());
            item.setQuantity(updatedItem.getQuantity());
            item.setPrice(updatedItem.getPrice());
            item.setSupplier(updatedItem.getSupplier());
            item.setCategory(updatedItem.getCategory());
            item.setThreshold(updatedItem.getThreshold());
            item.setReorderQty(updatedItem.getReorderQty());
            return itemRepository.save(item);
        }).orElseThrow(() -> new ResourceNotFoundException(
                "Item not found with id: " + id));
    }

    // Delete item
    public void deleteItem(Long id) {
        if (!itemRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Item not found with id: " + id);
        }
        itemRepository.deleteById(id);
    }
}