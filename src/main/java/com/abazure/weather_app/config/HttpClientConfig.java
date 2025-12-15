package com.abazure.weather_app.config;

import com.abazure.weather_app.config.properties.OpenWeatherApiProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Configuration
@RequiredArgsConstructor
public class HttpClientConfig {

    private final OpenWeatherApiProperties props;

    @Bean
    @Qualifier("geocodingApiClient")
    public RestClient geocodingApiClient() {
        return RestClient.builder()
                .baseUrl(props.geocodingApiUrl())
                .defaultUriVariables(
                        Map.of("apiKey", props.apiKey())
                )
                .build();
    }

    @Bean
    @Qualifier("weatherApiClient")
    public RestClient weatherApiClient() {
        return RestClient.builder()
                .baseUrl(props.weatherApiUrl())
                .defaultUriVariables(
                        Map.of("apiKey", props.apiKey())
                )
                .build();
}
}
