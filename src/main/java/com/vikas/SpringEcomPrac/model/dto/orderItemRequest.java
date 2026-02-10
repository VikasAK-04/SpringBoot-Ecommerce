package com.vikas.SpringEcomPrac.model.dto;

public record orderItemRequest(
        int productId,
        int quantity
) {
}
