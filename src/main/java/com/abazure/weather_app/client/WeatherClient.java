package com.abazure.weather_app.client;

import com.abazure.weather_app.dto.WeatherResponse;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class WeatherClient {

    private final RestClient weatherApiClient;

    public WeatherClient(@Qualifier("weatherApiClient") RestClient weatherApiClient) {
        this.weatherApiClient = weatherApiClient;
    }

    public WeatherResponse getWeatherByCoordinates(String lat, String lon) {

        return weatherApiClient.get()
                .uri(uriBuilder -> uriBuilder
                        .queryParam("lat", lat)
                        .queryParam("lon", lon)
                        .queryParam("appid", "{apiKey}")
                        .build()
                )
                .retrieve().
                onStatus(HttpStatusCode::is5xxServerError, ((request, response) ->{
                        })
                ).onStatus(HttpStatusCode::isError, ((request, response) ->{



                        })
                )
                .body(WeatherResponse.class);
    }
}
