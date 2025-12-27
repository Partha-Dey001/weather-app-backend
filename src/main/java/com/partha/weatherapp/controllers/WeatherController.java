package com.partha.weatherapp.controllers;

import com.partha.weatherapp.dto.WeatherResponse;
import com.partha.weatherapp.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin
@RestController
@RequestMapping("/api")
public class WeatherController {

    private final WeatherService weatherService;

    @Autowired
    public WeatherController (WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping("/weather")
    public WeatherResponse getWeatherForCity (@RequestParam String city) {
        return weatherService.getWeather(city);
    }
}
