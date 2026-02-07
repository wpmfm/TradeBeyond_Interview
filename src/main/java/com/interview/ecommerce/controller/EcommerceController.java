package com.interview.ecommerce.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.interview.ecommerce.dto.OrderRequest;
import com.interview.ecommerce.dto.OrderResponse;
import com.interview.ecommerce.dto.OrderUpdateRequest;
import com.interview.ecommerce.entity.Product;
import com.interview.ecommerce.service.EcommerceService;

@RestController
@RequestMapping("/api")
public class EcommerceController {

    @Autowired
    private EcommerceService ecommerceService;

    // 1. Get Product by Id
    // Endpoint: GET /api/product/{product_id}
    @GetMapping("/product/{product_id}")
    public ResponseEntity<Product> getProductById(@PathVariable("product_id") Long productId) {
        return ResponseEntity.ok(ecommerceService.getProductById(productId));
    }

    // 2. Create Order
    // Endpoint: POST /api/order
    @PostMapping("/order")
    public ResponseEntity<OrderResponse> createOrder(@RequestBody OrderRequest request) {
        return ResponseEntity.ok(ecommerceService.createOrder(request));
    }

    // 3. Patch Order by order_id
    // Endpoint: PATCH /api/order/{order_id}
    @PatchMapping("/order/{order_id}")
    public ResponseEntity<OrderResponse> updateOrder(
            @PathVariable("order_id") Long orderId,
            @RequestBody OrderUpdateRequest request) {
        return ResponseEntity.ok(ecommerceService.updateOrder(orderId, request));
    }

    // 4. Delete Order by order_id
    // Endpoint: DELETE /api/order/{order_id}
    @DeleteMapping("/order/{order_id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable("order_id") Long orderId) {
        ecommerceService.deleteOrder(orderId);
        return ResponseEntity.noContent().build();
    }

    // 5. Delete Users (In the meantime, all user order references need to be deleted.)
    // Endpoint: DELETE /api/user/{userId}
    @DeleteMapping("/user/{userId}")
    public ResponseEntity<Void> deleteUser(@PathVariable("userId") String userId) {
        ecommerceService.deleteUser(userId);
        return ResponseEntity.noContent().build();
    }

    // 6. Get Order by User
    // Endpoint: GET /api/order/{userId}
    // Note: The path /api/order/{userId} strictly conflicts with DELETE /api/order/{order_id} 
    // and PATCH /api/order/{order_id} if user IDs are numeric like order IDs.
    // However, Spring usually differentiates by method. 
    // BUT: "GET /api/order/{id}" vs "DELETE /api/order/{id}". 
    // The issue is if I had "GET /api/order/{orderId}", it would conflict.
    // The requirement says: GET /api/order/{userId} -> This gets ALL orders for a user.
    // It's poor API design usually (should be /api/users/{id}/orders), but I will follow the requirement exactly.
    @GetMapping("/order/{userId}")
    public ResponseEntity<List<OrderResponse>> getOrdersByUser(@PathVariable("userId") String userId) {
        return ResponseEntity.ok(ecommerceService.getOrdersByUserId(userId));
    }
}
