package com.abazure.weather_app.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record GeocodingResponse(
        @JsonProperty("lat")
        String latitude,
        @JsonProperty("lon")
        String longitude
) {
}
