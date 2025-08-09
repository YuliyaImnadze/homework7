package org.example.paymentservice.dto.response.external;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductDtoResponse {

    private String accountNumber;

    private BigDecimal balance;

    private String productType;

    private UserDtoResponse user;


}
