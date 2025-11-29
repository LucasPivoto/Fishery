package br.edu.unifei.ecot12.fishery;

public class Reel extends Equipment {

    private String gearRatio;
    private float lineCapacity;
    protected Reel reel;

    public Reel(int idEquipment, String name, String description, float value, float weight, Stock stock, String gearRatio, float lineCapacity) {
        super(idEquipment, name, description, value, weight);
        this.gearRatio = gearRatio;
        this.lineCapacity = lineCapacity;
    }

    @Override
    public void maintenance() {
        System.out.println("Performing specialized maintenance on reel: " + this.getName());
    }

    public String getGearRatio() {
        return gearRatio;
    }
    public void setGearRatio(String gearRatio) {
        this.gearRatio = gearRatio;
    }
    public float getLineCapacity() {
        return lineCapacity;
    }
    public void setLineCapacity(float lineCapacity) {
        this.lineCapacity = lineCapacity;
    }

}
