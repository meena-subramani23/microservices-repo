package com.microlearn.inventory_service.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.microlearn.inventory_service.repository.InventoryRepository;


import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService{

	
	private final InventoryRepository inventoryRepository;
	
	@Override
	@Transactional(readOnly = true)
	public boolean isStock(String skuCode) {
		return inventoryRepository.findBySkuCode(skuCode).isPresent(); 
		 
	}

}
