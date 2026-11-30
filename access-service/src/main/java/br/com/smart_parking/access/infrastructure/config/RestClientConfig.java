package br.com.smart_parking.access.infrastructure.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    @Bean
    public RestClient parkingRestClient(RestClient.Builder builder,
                                        @Value("${smart-parking.services.parking-url}") String baseUrl) {
        return builder.clone().baseUrl(baseUrl).build();
    }

    @Bean
    public RestClient pricingRestClient(RestClient.Builder builder,
                                        @Value("${smart-parking.services.pricing-url}") String baseUrl) {
        return builder.clone().baseUrl(baseUrl).build();
    }

    @Bean
    public RestClient subscriptionRestClient(RestClient.Builder builder,
                                             @Value("${smart-parking.services.subscription-url}") String baseUrl) {
        return builder.clone().baseUrl(baseUrl).build();
    }
}
