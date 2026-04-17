package com.microlearn.product_service.service;

import java.util.List;

import com.microlearn.product_service.dto.ProductRequest;
import com.microlearn.product_service.dto.ProductResponse;

public interface ProductService {
	
	void createProduct(ProductRequest productRequest);

	List<ProductResponse> getAllProducts();

}
