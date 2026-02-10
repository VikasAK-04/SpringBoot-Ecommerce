package com.vikas.SpringEcomPrac.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    private Product product;
    private int quantity;
    private BigDecimal totalPrice;

    @ManyToOne(fetch = FetchType.LAZY)
    private Order order;


//    public OrderItem(int id, Product product, int quantity, BigDecimal totalPrice, Order order) {
//        this.id = id;
//        this.product = product;
//        this.quantity = quantity;
//        this.totalPrice = totalPrice;
//        this.order = order;
//    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }


//    @Override
//    public String toString() {
//        return "OrderItem{" +
//                "id=" + id +
//                ", product=" + product +
//                ", quantity=" + quantity +
//                ", totalPrice=" + totalPrice +
//                ", order=" + order +
//                '}';
//    }
}
