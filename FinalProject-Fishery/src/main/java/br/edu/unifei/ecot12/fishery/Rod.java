package br.edu.unifei.ecot12.fishery;

public class Rod extends Equipment {

    private String material;
    private float length;
    protected Rod rod;

    public Rod(int idEquipment, String name, String description, float value, float weight, Stock stock, String material, float length) {
        super(idEquipment, name, description, value, weight);
        this.material = material;
        this.length = length;
    }

    @Override
    public void maintenance() {
        System.out.println("Performing specialized maintenance on rod: " + this.getName());
    }

    public String getMaterial() {
        return material;
    }
    public void setMaterial(String material) {
        this.material = material;
    }
    public float getLength() {
        return length;
    }
    public void setLength(float length) {
        this.length = length;
    }

}
