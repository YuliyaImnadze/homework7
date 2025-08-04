package org.example.productservice.dto.request;

import lombok.*;
import org.example.productservice.entity.ProductType;

import java.math.BigDecimal;

@Data
public class ProductDtoRequest {

    private String accountNumber;

    private BigDecimal balance = BigDecimal.ZERO;

    private ProductType productType;

    private Long userId;
}
