package com.partha.weatherapp.dto;

public class WeatherResponse {
    private String city;
    private double temperature;
    private String description;

    public void setCity(String city) {
        this.city = city;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
