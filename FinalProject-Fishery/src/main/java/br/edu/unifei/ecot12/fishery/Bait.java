package br.edu.unifei.ecot12.fishery;

public class Bait extends Equipment {

    private String baitType;
    private String color;
    private float weight;
    protected Bait bait;

    public Bait(int idEquipment, String name, String description, float value, float weight, Stock stock, String baitType, String color, float baitWeight) {
        super(idEquipment, name, description, value, weight);
        this.baitType = baitType;
        this.color = color;
        this.weight = baitWeight;
    }

    @Override
    public void maintenance() { 
        System.out.println("Performing specialized maintenance on bait: " + this.getName());
    }

    public String getBaitType() {
        return baitType;
    }
    public void setBaitType(String baitType) {
        this.baitType = baitType;
    }
    public String getColor() {
        return color;
    }
    public void setColor(String color) {
        this.color = color;
    }
    public float getWeight() {
        return weight;
    }
    public void setWeight(float weight) {
        this.weight = weight;
    }

}
