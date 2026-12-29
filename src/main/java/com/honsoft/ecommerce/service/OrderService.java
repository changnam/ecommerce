package com.honsoft.ecommerce.service;

import java.util.List;

import com.honsoft.ecommerce.dto.OrderRequest;
import com.honsoft.ecommerce.entity.Order;
import com.honsoft.ecommerce.entity.User;

public interface OrderService {
	Order createOrder(List<OrderRequest> requests, User user);
}
