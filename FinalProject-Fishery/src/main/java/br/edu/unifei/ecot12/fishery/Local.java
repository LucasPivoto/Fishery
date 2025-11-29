package br.edu.unifei.ecot12.fishery;

import java.util.ArrayList;
import java.util.List;

public class Local {

    private int idLocal;
    private String name;
    private String coordinates;
    private float localDepth;

    private List<Fishery> fisheries;
    private Weather weather;
    private WaterCondition waterCondition;

    public Local(int idLocal, String name, String coordinates, float localDepth) {
        this.idLocal = idLocal;
        this.name = name;
        this.coordinates = coordinates;
        this.localDepth = localDepth;
        this.fisheries = new ArrayList<>();
        this.weather = null;
        this.waterCondition = null;
    }

    public boolean acessibleByBoat() {
        if(weather.getCondition() != null) {
            if(weather.getCondition().equals("Clean")) {
                System.out.println("Checking if local " + this.name + " is accessible by boat.");
                return true;
            }
            else {
                System.out.println("Local " + this.name + " is not accessible by boat due to weather conditions.");
                return false;
            }
        } else {
            System.out.println("Weather data not available for local " + this.name + ".");
            return false;
        }
    }

    public int getIdLocal() {
        return idLocal;
    }
    public void setIdLocal(int idLocal) {
        this.idLocal = idLocal;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getCoordinates() {
        return coordinates;
    }
    public void setCoordinates(String coordinates) {
        this.coordinates = coordinates;
    }
    public float getLocalDepth() {
        return localDepth;
    }
    public void setLocalDepth(float localDepth) {
        this.localDepth = localDepth;
    }
    public List<Fishery> getFisheries() {
        return fisheries;
    }
    public void setFisheries(List<Fishery> fisheries) {
        this.fisheries = fisheries;
    }
    public Weather getWeather() {
        return weather;
    }
    public void setWeather(Weather weather) {
        this.weather = weather;
    }
    public WaterCondition getWaterCondition() {
        return waterCondition;
    }
    public void setWaterCondition(WaterCondition waterCondition) {
        this.waterCondition = waterCondition;
    }
}
