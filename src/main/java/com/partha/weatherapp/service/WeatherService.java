package com.partha.weatherapp.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.partha.weatherapp.dto.WeatherResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WeatherService {

    private final RestTemplate restTemplate;

    @Value("${weather.api.key}")
    private String apiKey;

    @Value("${weather.api.url}")
    private String WEATHER_API_URL;

    public WeatherService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public WeatherResponse getWeather(String city) {
        String finalAPI = WEATHER_API_URL.replace("KEY", apiKey).replace("CITY", city);

        JsonNode root = restTemplate.getForObject(finalAPI, JsonNode.class);
        JsonNode location = root.path("location");
        JsonNode current = root.path("current");

        String cityName = location.path("name").asText();
        double temperature = current.path("temperature").asDouble();
        String description = current.path("weather_descriptions").get(0).asText();

        WeatherResponse response = new WeatherResponse();
        response.setCity(cityName);
        response.setTemperature(temperature);
        response.setDescription(description);

        return response;
    }
}
