package com.microlearn.order_service.service;

import com.microlearn.order_service.dto.OrderRequest;

public interface OrderService {

	public void placeOrder(OrderRequest orderRequest);
}
