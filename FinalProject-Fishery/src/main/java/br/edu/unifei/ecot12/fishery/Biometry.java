package br.edu.unifei.ecot12.fishery;

public class Biometry {

    private int idBiometry;
    private float length;
    private float weight;
    private float width;
    private String healthCondition;

    private Capture capture;

    public Biometry(int idBiometry, float length, float weight, float width, String healthCondition, Capture capture) {
        this.idBiometry = idBiometry;
        this.length = length;
        this.weight = weight;
        this.width = width;
        this.healthCondition = healthCondition;
        this.capture = capture;
    }

    public float calculateBMTIndex() {
        if (length * width == 0) return 0.0f;
        return (weight / (length * width));
    }
    

    public int getIdBiometry() {
        return idBiometry;
    }
    public void setIdBiometry(int idBiometry) {
        this.idBiometry = idBiometry;
    }
    public float getLength() {
        return length;
    }
    public void setLength(float length) {
        this.length = length;
    }
    public float getWeight() {
        return weight;
    }
    public void setWeight(float weight) {
        this.weight = weight;
    }
    public float getWidth() {
        return width;
    }
    public void setWidth(float width) {
        this.width = width;
    }
    public String getHealthCondition() {
        return healthCondition;
    }
    public void setHealthCondition(String healthCondition) {
        this.healthCondition = healthCondition;
    }
    public Capture getCapture() {
        return capture;
    }
    public void setCapture(Capture capture) {
        this.capture = capture;
    }

}
