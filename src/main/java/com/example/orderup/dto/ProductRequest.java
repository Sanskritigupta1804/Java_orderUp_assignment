package com.example.orderup.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Getter;
@Getter
@Builder
public class ProductRequest {
    @NotBlank(message = "For adding product name is required")
    private String name;
    @Min(value = 0, message = "Stock quantity should be positive")
    private int stock;
}
