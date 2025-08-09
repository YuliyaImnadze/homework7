package org.example.paymentservice.dto.request;

import java.math.BigDecimal;

public record PaymentRequest(Long productId, BigDecimal amount) {
}
