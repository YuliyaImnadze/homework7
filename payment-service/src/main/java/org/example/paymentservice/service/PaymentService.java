package org.example.paymentservice.service;

import lombok.RequiredArgsConstructor;
import org.example.paymentservice.dto.response.external.ProductDtoResponse;
import org.example.paymentservice.exception.ApplicationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final ProductClient productClient;

    public String executePayment(Long productId, BigDecimal amount) {
        ProductDtoResponse product = productClient.getProductById(productId);

        if (product == null) {
            throw new ApplicationException(HttpStatus.BAD_REQUEST,
                    "There is no data about the product with the id=%d".formatted(productId));
        }

        if (product.getBalance().compareTo(amount) < 0) {
            throw new ApplicationException(HttpStatus.BAD_REQUEST,
                    ("There are not enough funds on the product with the id=%d to make a payment for the amount %s. " +
                            "Current balance: %s").formatted(productId, amount, product.getBalance()));
        }

        BigDecimal newBalance = product.getBalance().subtract(amount);
        ProductDtoResponse productDtoResponse = productClient.updateBalance(productId, newBalance);
        return "Payment for product with id=%d was completed. Current balance: %s"
                .formatted(productId, productDtoResponse.getBalance());
    }
}
