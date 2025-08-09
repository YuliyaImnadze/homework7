package org.example.paymentservice.controller;

import lombok.RequiredArgsConstructor;
import org.example.paymentservice.dto.request.PaymentRequest;
import org.example.paymentservice.dto.response.BaseResponse;
import org.example.paymentservice.service.PaymentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/payment")
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    public ResponseEntity<?> executePayment(@RequestBody PaymentRequest request) {
        String paymentResponse = paymentService.executePayment(request.productId(), request.amount());
        return ResponseEntity.ok(new BaseResponse(HttpStatus.OK, paymentResponse));
    }
}
