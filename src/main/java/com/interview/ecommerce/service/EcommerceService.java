package com.interview.ecommerce.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.interview.ecommerce.dto.OrderRequest;
import com.interview.ecommerce.dto.OrderResponse;
import com.interview.ecommerce.dto.OrderUpdateRequest;
import com.interview.ecommerce.entity.Order;
import com.interview.ecommerce.entity.Product;
import com.interview.ecommerce.entity.User;
import com.interview.ecommerce.repository.OrderRepository;
import com.interview.ecommerce.repository.ProductRepository;
import com.interview.ecommerce.repository.UserRepository;

@Service
public class EcommerceService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProductRepository productRepository;

    public Product getProductById(Long productId) {
        return productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    @Transactional
    public OrderResponse createOrder(OrderRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        Order order = new Order();
        order.setUser(user);
        order.setProduct(product);
        order.setOrderAmount(request.getOrderAmount());

        Order savedOrder = orderRepository.save(order);
        return mapToOrderResponse(savedOrder);
    }

    @Transactional
    public OrderResponse updateOrder(Long orderId, OrderUpdateRequest request) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        
        if (request.getOrderAmount() != null) {
            order.setOrderAmount(request.getOrderAmount());
        }

        Order savedOrder = orderRepository.save(order);
        return mapToOrderResponse(savedOrder);
    }

    @Transactional
    public void deleteOrder(Long orderId) {
        if (!orderRepository.existsById(orderId)) {
            throw new RuntimeException("Order not found");
        }
        orderRepository.deleteById(orderId);
    }

    @Transactional
    public void deleteUser(String userId) {
        if (!userRepository.existsById(userId)) {
            throw new RuntimeException("User not found");
        }
        // Because of CascadeType.ALL in User entity, this will delete associated orders
        userRepository.deleteById(userId);
    }

    public List<OrderResponse> getOrdersByUserId(String userId) {
        // Verify user exists (optional, depends on requirement, but good practice)
        if (!userRepository.existsById(userId)) {
            throw new RuntimeException("User not found");
        }
        
        return orderRepository.findByUser_UserId(userId).stream()
                .map(this::mapToOrderResponse)
                .collect(Collectors.toList());
    }

    private OrderResponse mapToOrderResponse(Order order) {
        OrderResponse response = new OrderResponse();
        response.setOrderId(order.getOrderId());
        response.setUserId(order.getUser().getUserId());
        response.setProductId(order.getProduct().getProductId());
        response.setOrderAmount(order.getOrderAmount());
        
        // Calculate Total Cost
        // order_amount * unit_price * (1+tax_rate)
        BigDecimal price = order.getProduct().getUnitPrice();
        BigDecimal tax = order.getProduct().getProductCategory().getTaxRate();
        BigDecimal amount = BigDecimal.valueOf(order.getOrderAmount());
        
        BigDecimal totalCost = amount.multiply(price).multiply(BigDecimal.ONE.add(tax));
        response.setTotalCost(totalCost);
        
        return response;
    }
}
