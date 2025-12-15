package com.abazure.weather_app.client;

import com.abazure.weather_app.dto.GeocodingResponse;
import com.abazure.weather_app.dto.WeatherRequest;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;

import java.util.Arrays;

@Component
public class GeocodingClient {

    private final RestClient geocodingApiClient;

    public GeocodingClient(
            @Qualifier("geocodingApiClient") RestClient geocodingApiClient
    ) {
        this.geocodingApiClient = geocodingApiClient;
    }

    public List<GeocodingResponse> getCoordinates(WeatherRequest request) {

        GeocodingResponse[] response = geocodingApiClient.get()
                .uri(uriBuilder -> uriBuilder
                        .queryParam("q", request.city())
                        .queryParam("limit", 1)
                        .queryParam("appid", "{apiKey}")
                        .build()
                )
                .retrieve()
                .body(GeocodingResponse[].class);

        return response == null
                ? List.of()
                : Arrays.asList(response);
    }
}

