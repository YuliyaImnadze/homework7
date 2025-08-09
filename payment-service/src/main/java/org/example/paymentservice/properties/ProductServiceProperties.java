package org.example.paymentservice.properties;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "external.product-service")
public class ProductServiceProperties {

    private String url;
}
