package org.example.paymentservice.service;

import lombok.RequiredArgsConstructor;
import org.example.paymentservice.dto.response.external.ProductDtoResponse;
import org.example.paymentservice.exception.ApplicationException;
import org.example.paymentservice.properties.ProductServiceProperties;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class ProductClient {

    private final RestTemplate restTemplate;
    private final ProductServiceProperties productServiceProperties;

    public ProductDtoResponse getProductById(Long productId) {
        String url = productServiceProperties.getUrl() + "/" + productId;
        try {
            return restTemplate.getForObject(url, ProductDtoResponse.class);
        } catch (HttpClientErrorException e) {
            throw new ApplicationException(e.getStatusCode(), e.getResponseBodyAsString());
        }
    }

    public ProductDtoResponse updateBalance(Long productId, BigDecimal newBalance) {
        String url = String.format("%s/%d/balance?amount=%s",
                productServiceProperties.getUrl(), productId, newBalance);
        try {
            return restTemplate.patchForObject(
                    url,
                    null,
                    ProductDtoResponse.class,
                    productId, newBalance
            );
        } catch (HttpClientErrorException e) {
            throw new ResponseStatusException(e.getStatusCode(), e.getResponseBodyAsString());
        }
    }

}
