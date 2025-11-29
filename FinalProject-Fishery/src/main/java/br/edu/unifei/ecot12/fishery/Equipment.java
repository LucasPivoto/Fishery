package br.edu.unifei.ecot12.fishery;

public abstract class Equipment {

    private int idEquipment;
    private String name;
    private String description;
    private float value;
    private float weight;

    public Equipment(int idEquipment, String name, String description, float value, float weight) {
        this.idEquipment = idEquipment;
        this.name = name;
        this.description = description;
        this.value = value;
        this.weight = weight;
    }

    public void maintenance() {
        System.out.println("Performing maintenance on equipment: " + this.name);
    }


    public int getIdEquipment() {
        return idEquipment;
    }
    public void setIdEquipment(int idEquipment) {
        this.idEquipment = idEquipment;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public float getValue() {
        return value;
    }
    public void setValue(float value) {
        this.value = value;
    }
    public float getWeight() {
        return weight;
    }
    public void setWeight(float weight) {
        this.weight = weight;
    }

}
