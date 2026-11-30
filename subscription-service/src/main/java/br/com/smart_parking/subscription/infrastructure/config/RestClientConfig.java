package br.com.smart_parking.subscription.infrastructure.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    @Bean
    public RestClient customerRestClient(RestClient.Builder builder,
                                         @Value("${smart-parking.services.customer-url}") String baseUrl) {
        return builder.clone().baseUrl(baseUrl).build();
    }
}
