package br.edu.unifei.ecot12.fishery;

import java.util.List;
import java.util.ArrayList;

public class Stock {
    
    private int idStock;
    private int maxCapacity;
    private String location;
    private Fisherman fishermen;
    private List<Equipment> equipments;
    
    public Stock(int idStock, String location, int maxCapacity, Fisherman fishermen, List<Equipment> equipments) {
        this.idStock = idStock;
        this.maxCapacity = maxCapacity;
        this.location = location;
        this.fishermen = fishermen;
        this.equipments = new ArrayList<Equipment>();
    }

    public void addItem(Equipment equipment) {
        if (this.equipments.size() < this.maxCapacity) {
            this.equipments.add(equipment);
            System.out.println("Equipment " + equipment.getName() + " added to stock.");
        } else {
            System.out.println("Error: Stock is at maximum capacity. Cannot add more equipment.");
        }

    }

    public void removeItem(Equipment equipment) {
        if (this.equipments.contains(equipment)) {
            this.equipments.remove(equipment);
            System.out.println("Equipment " + equipment.getName() + " removed from stock.");
        } else {
            System.out.println("Error: Equipment " + equipment.getName() + " not found in stock.");
        }
    }

    public void listStockItems() {
        System.out.println("Stock Items:");
        for (Equipment equipment : this.equipments) {
            System.out.println("- " + equipment.getName() + ": " + equipment.getDescription());
        }
    }

    public int getIdStock() {
        return idStock;
    }
    public void setIdStock(int idStock) {
        this.idStock = idStock;
    }
    public int getMaxCapacity() {
        return maxCapacity;
    }
    public void setMaxCapacity(int maxCapacity) {
        this.maxCapacity = maxCapacity;
    }
    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        this.location = location;
    }
    public Fisherman getFishermen() {
        return fishermen;
    }
    public void setFishermen(Fisherman fishermen) {
        this.fishermen = fishermen;
    }
    public List<Equipment> getEquipments() {
        return equipments;
    }
    public void setEquipments(List<Equipment> equipments) {
        this.equipments = equipments;
    }

}
