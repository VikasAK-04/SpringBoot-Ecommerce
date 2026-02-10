package com.vikas.SpringEcomPrac.service;


import com.vikas.SpringEcomPrac.model.Order;
import com.vikas.SpringEcomPrac.model.OrderItem;
import com.vikas.SpringEcomPrac.model.Product;
import com.vikas.SpringEcomPrac.model.dto.OrderItemResponse;
import com.vikas.SpringEcomPrac.model.dto.OrderRequest;
import com.vikas.SpringEcomPrac.model.dto.OrderResponse;
import com.vikas.SpringEcomPrac.model.dto.orderItemRequest;
import com.vikas.SpringEcomPrac.repo.OrderRepo;
import com.vikas.SpringEcomPrac.repo.ProductRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class OrderService
{
    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private OrderRepo orderRepo;

    @Transactional
    public OrderResponse placeOrder(OrderRequest request)
    {
        System.out.println("PLACE ORDER API HIT");
        Order order = new Order();
        String orderId = "ORD" + UUID.randomUUID().toString().substring(0,8).toUpperCase();
        order.setOrderId(orderId);
        order.setCustomerName(request.customerName());
        order.setEmail(request.email());
        order.setStatus("PLACED");
        order.setOrderDate(LocalDate.now());

        List<OrderItem>orderItems=new ArrayList<>();
        for(orderItemRequest itemReq:request.items()){
            Product product = productRepo.findById(itemReq.productId()).orElseThrow(()-> new RuntimeException("Product not found"));
            product.setStockQuantity(product.getStockQuantity()- itemReq.quantity());
            productRepo.save(product);


            OrderItem orderItem = OrderItem.builder()
                    .product(product)
                    .quantity(itemReq.quantity())
                    .totalPrice(product.getPrice().multiply(BigDecimal.valueOf(itemReq.quantity())))
                    .order(order)
                    .build();



            orderItems.add(orderItem);
        }
        order.setOrderItems(orderItems);
        Order savedOrder=orderRepo.save(order);

        List<OrderItemResponse> itemResponses=new ArrayList<>();
        for(OrderItem item:order.getOrderItems()){
            OrderItemResponse orderItemResponse = new OrderItemResponse(
                    item.getProduct().getName(),
                    item.getQuantity(),
                    item.getTotalPrice()
            );
            itemResponses.add(orderItemResponse);
        }

        OrderResponse orderResponse = new OrderResponse(
                savedOrder.getOrderId(),
                savedOrder.getCustomerName(),
                savedOrder.getEmail(),
                savedOrder.getStatus(),
                savedOrder.getOrderDate(),
                itemResponses
        );

        return orderResponse;
    }

    public List<OrderResponse> getAllOrderResponses()
    {

        List<Order> orders = orderRepo.findAll();
        List<OrderResponse>orderResponses = new ArrayList<>();
        for(Order order : orders){

            List<OrderItemResponse>itemResponses = new ArrayList<>();
            for(OrderItem item : order.getOrderItems()){
                OrderItemResponse orderItemResponse = new OrderItemResponse(
                        item.getProduct().getName(),
                        item.getQuantity(),
                        item.getTotalPrice()
                );
                itemResponses.add(orderItemResponse);
            }
            OrderResponse orderResponse = new OrderResponse(
                    order.getOrderId(),
                    order.getCustomerName(),
                    order.getEmail(),
                    order.getStatus(),
                    order.getOrderDate(),
                    itemResponses
            );
            orderResponses.add(orderResponse);

        }
        return orderResponses;
    }
}
