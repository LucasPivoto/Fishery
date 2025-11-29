package br.edu.unifei.ecot12.fishery;

import java.util.ArrayList;
import java.util.List;

public class Ship {

    private int idShip;
    private String name;
    private String shipType;
    private float capacity;
    private List<Fishery> fisheryUsedIn;

    public Ship(int idShip, String name, String shipType, float capacity) {
        this.idShip = idShip;
        this.name = name;
        this.shipType = shipType;
        this.capacity = capacity;
        this.fisheryUsedIn = new ArrayList<>();
    }

    public void maintenance() {
        System.out.println("Performing maintenance on ship: " + this.name);
    }

    public int getIdShip() {
        return idShip;
    }
    public void setIdShip(int idShip) {
        this.idShip = idShip;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getShipType() {
        return shipType;
    }
    public void setShipType(String shipType) {
        this.shipType = shipType;
    }
    public float getCapacity() {
        return capacity;
    }
    public void setCapacity(float capacity) {
        this.capacity = capacity;
    }
    public List<Fishery> getFisheryUsedIn() {
        return fisheryUsedIn;
    }
    public void setFisheryUsedIn(List<Fishery> fisheryUsedIn) {
        this.fisheryUsedIn = fisheryUsedIn;
    }

}
