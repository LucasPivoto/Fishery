package br.edu.unifei.ecot12.fishery;

public class WaterCondition {

    private int idWaterCondition;
    private float waterTemperature;
    private float pH;
    private float oxygenLevel;

    private Local location;

    public WaterCondition(int idWaterCondition, float waterTemperature, float pH, float oxygenLevel, Local location) {
        this.idWaterCondition = idWaterCondition;
        this.waterTemperature = waterTemperature;
        this.pH = pH;
        this.oxygenLevel = oxygenLevel;
        this.location = location;
    }

    public void analyzeCondition() {
        System.out.println("Analyzing water condition: Temperature = " + this.waterTemperature + ", pH = " + this.pH + ", Oxygen Level = " + this.oxygenLevel);
    }

    public int getIdWaterCondition() {
        return idWaterCondition;
    }
    public void setIdWaterCondition(int idWaterCondition) {
        this.idWaterCondition = idWaterCondition;
    }
    public float getWaterTemperature() {
        return waterTemperature;
    }
    public void setWaterTemperature(float waterTemperature) {
        this.waterTemperature = waterTemperature;
    }
    public float getPH() {
        return pH;
    }
    public void setPH(float pH) {
        this.pH = pH;
    }
    public float getOxygenLevel() {
        return oxygenLevel;
    }
    public void setOxygenLevel(float oxygenLevel) {
        this.oxygenLevel = oxygenLevel;
    }
    public Local getLocation() {
        return location;
    }
    public void setLocation(Local location) {
        this.location = location;
    }

}
