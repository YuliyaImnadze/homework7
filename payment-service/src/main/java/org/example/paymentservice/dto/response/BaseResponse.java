package org.example.paymentservice.dto.response;

import lombok.Data;
import org.springframework.http.HttpStatusCode;

import java.time.LocalDateTime;

@Data
public class BaseResponse {

    private HttpStatusCode statusCode;
    private String message;
    private LocalDateTime timestamp;

    public BaseResponse(HttpStatusCode statusCode, String message) {
        this.statusCode = statusCode;
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }
}
