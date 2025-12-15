package com.abazure.weather_app.service;

import com.abazure.weather_app.client.GeocodingClient;
import com.abazure.weather_app.client.WeatherClient;
import com.abazure.weather_app.dto.WeatherRequest;
import com.abazure.weather_app.dto.WeatherResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class WeatherService {

    private final WeatherClient weatherClient;
    private  final GeocodingClient geocodingClient;


    public WeatherResponse getWeatherByCity(WeatherRequest request) {
        var coordinates = geocodingClient.getCoordinates(request);
        return weatherClient.getWeatherByCoordinates(
                coordinates.get(0).latitude(),
                coordinates.get(0).longitude()
        );
    }

}
