package com.abazure.weather_app.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record WeatherResponse(

        @JsonProperty("weather")
        List<WeatherDetail> weather

) {

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record WeatherDetail(
            @JsonProperty("main")
            String main,
            @JsonProperty("description")
            String description
    ) {}
}