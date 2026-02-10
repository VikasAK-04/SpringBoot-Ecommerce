package com.vikas.SpringEcomPrac.model.dto;

import java.util.List;

public record OrderRequest(
        String customerName,
        String email,
        List<orderItemRequest> items
) {
}
