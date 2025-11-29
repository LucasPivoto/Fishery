package br.edu.unifei.ecot12.fishery;

import java.util.ArrayList;
import java.util.List;

public class Weather {

    private int idWeather;
    private String fisheryDateForecast;
    private float temperature;
    private float windSpeed;
    private String condition;
    private float rainProbability;

    private Local location;
    private List<Fishery> relevantFisheries;

    public Weather(int idWeather, String fisheryDateForecast, float temperature, float windSpeed,
                   String condition, float rainProbability, Local location) {
        this.idWeather = idWeather;
        this.fisheryDateForecast = fisheryDateForecast;
        this.temperature = temperature;
        this.windSpeed = windSpeed;
        this.condition = condition;
        this.rainProbability = rainProbability;
        this.location = location;
        this.relevantFisheries = new ArrayList<>();
    }

    public void fetchWeatherData() {
        System.out.println("Fetching weather data for location: " + this.location.getName());
    }

    public void displayForecast() {
        System.out.println("Weather Forecast for " + this.location.getName() + " on " + this.fisheryDateForecast + ":");
        System.out.println("Temperature: " + this.temperature + "°C");
        System.out.println("Wind Speed: " + this.windSpeed + " km/h");
        System.out.println("Condition: " + this.condition);
        System.out.println("Rain Probability: " + this.rainProbability + "%");
    }

    public int getIdWeather() {
        return idWeather;
    }
    public void setIdWeather(int idWeather) {
        this.idWeather = idWeather;
    }
    public String getFisheryDateForecast() {
        return fisheryDateForecast;
    }
    public void setFisheryDateForecast(String fisheryDateForecast) {
        this.fisheryDateForecast = fisheryDateForecast;
    }
    public float getTemperature() {
        return temperature;
    }
    public void setTemperature(float temperature) {
        this.temperature = temperature;
    }
    public float getWindSpeed() {
        return windSpeed;
    }
    public void setWindSpeed(float windSpeed) {
        this.windSpeed = windSpeed;
    }
    public String getCondition() {
        return condition;
    }
    public void setCondition(String condition) {
        this.condition = condition;
    }
    public float getRainProbability() {
        return rainProbability;
    }
    public void setRainProbability(float rainProbability) {
        this.rainProbability = rainProbability;
    }
    public Local getLocation() {
        return location;
    }
    public void setLocation(Local location) {
        this.location = location;
    }
    public List<Fishery> getFishery() {
        return relevantFisheries;
    }
    public void setFishery(List<Fishery> relevantFisheries) {
        this.relevantFisheries = relevantFisheries;
    }

}
