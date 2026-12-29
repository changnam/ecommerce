package com.honsoft.ecommerce.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.honsoft.ecommerce.dto.OrderRequest;
import com.honsoft.ecommerce.entity.Order;
import com.honsoft.ecommerce.entity.OrderItem;
import com.honsoft.ecommerce.entity.Product;
import com.honsoft.ecommerce.entity.User;
import com.honsoft.ecommerce.repository.OrderRepository;
import com.honsoft.ecommerce.repository.ProductRepository;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    @Override
    @Transactional
    public Order createOrder(
            List<OrderRequest> requests,
            User user) {

        Order order = Order.create(user);

        for (OrderRequest request : requests) {

            Product product = productRepository
                .findById(request.productId())
                .orElseThrow(() ->
                    new EntityNotFoundException(
                        "Product not found"
                    )
                );

            OrderItem item = OrderItem.create(
                product,
                request.quantity()
            );

            order.addOrderItem(item);
        }

        order.calculateTotalAmount();

        return orderRepository.save(order);
    }
}
