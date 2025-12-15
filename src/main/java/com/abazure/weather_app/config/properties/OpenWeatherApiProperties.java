package com.abazure.weather_app.config.properties;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "openweatherapi")
public record OpenWeatherApiProperties(
        String weatherApiUrl,
        String geocodingApiUrl,
        String apiKey
) {
}
