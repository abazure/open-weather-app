package com.abazure.weather_app.controller;

import com.abazure.weather_app.dto.WeatherResponse;
import com.abazure.weather_app.service.WeatherService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/weather")
public class WeatherController {

    private final WeatherService weatherService;

    @GetMapping("/{city}")
    public ResponseEntity<WeatherResponse> getWeatherByCity(@PathVariable String city) {
        var weatherResponse = weatherService.getWeatherByCity(new com.abazure.weather_app.dto.WeatherRequest(city));
        return ResponseEntity.ok(weatherResponse);
    }

}
