package com.meta.productmanagementsystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ProductRequest(
        @NotBlank(message = "product name is required")
        String name,
        @NotNull(message = "price is required")
        Integer price,
        @NotNull(message = "Quantity is required")
        long quantity
) {
}
