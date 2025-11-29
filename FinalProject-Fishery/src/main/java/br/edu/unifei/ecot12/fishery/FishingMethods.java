package br.edu.unifei.ecot12.fishery;

import java.util.ArrayList;
import java.util.List;

public class FishingMethods {

    private int idMethod;
    private String nameMethod;
    private String descriptionMethod;
    private Equipment bestEquipment;

    private List<Fishery> fisheries;
    private List<Capture> captures;

    public FishingMethods(int idMethod, String nameMethod, String descriptionMethod, Equipment bestEquipment) {
        this.idMethod = idMethod;
        this.nameMethod = nameMethod;
        this.descriptionMethod = descriptionMethod;
        this.bestEquipment = bestEquipment;
        this.fisheries = new ArrayList<>();
        this.captures = new ArrayList<>();
    }

    public void describeMethod() {
        System.out.println("Fishing Method: " + nameMethod);
        System.out.println("Description: " + descriptionMethod);
        System.out.println("Best Equipment: " + bestEquipment.getIdEquipment());
    }

    public int getIdMethod() {
        return idMethod;
    }
    public void setIdMethod(int idMethod) {
        this.idMethod = idMethod;
    }
    public String getNameMethod() {
        return nameMethod;
    }
    public void setNameMethod(String nameMethod) {
        this.nameMethod = nameMethod;
    }
    public String getDescriptionMethod() {
        return descriptionMethod;
    }
    public void setDescriptionMethod(String descriptionMethod) {
        this.descriptionMethod = descriptionMethod;
    }
    public Equipment getBestEquipment() {
        return bestEquipment;
    }
    public void setBestEquipment(Equipment bestEquipment) {
        this.bestEquipment = bestEquipment;
    }
    public List<Fishery> getFisheries() {
        return fisheries;
    }
    public void setFisheries(List<Fishery> fisheries) {
        this.fisheries = fisheries;
    }
    public List<Capture> getCaptures() {
        return captures;
    }
    public void setCaptures(List<Capture> captures) {
        this.captures = captures;
    }

}
