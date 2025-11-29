package br.edu.unifei.ecot12.fishery;

import java.util.Date;

public class Capture {

    private int idCapture;
    private Date dateHour;
    private float weight;
    private float length;
    private boolean isReleased;

    private Fish fish;
    private Biometry biometry;
    private FishingMethods fishingMethod;
    private Fishery fishery;

    public Capture(int idCapture, Date dateHour, float weight, float length, boolean isReleased, Fish fish,
            Biometry biometry, FishingMethods fishingMethod, Fishery fishery) {
        this.idCapture = idCapture;
        this.dateHour = dateHour;
        this.weight = weight;
        this.length = length;
        this.isReleased = isReleased;
        this.fish = fish;
        this.biometry = biometry;
        this.fishingMethod = fishingMethod;
        this.fishery = fishery;
    }

    public boolean validateCapture() {
        if(this.length < this.fish.getMinSizeOfCapture()) {
            System.out.println("Capture length is less than the minimum size for this fish species.");
            return false;
        } else {
            System.out.println("Capture is valid for this fish species.");
            return true;
        }
    }

    public int getIdCapture() {
        return idCapture;
    }
    public void setIdCapture(int idCapture) {
        this.idCapture = idCapture;
    }
    public Date getDateHour() {
        return dateHour;
    }
    public void setDateHour(Date dateHour) {
        this.dateHour = dateHour;
    }
    public float getWeight() {
        return weight;
    }
    public void setWeight(float weight) {
        this.weight = weight;
    }
    public float getLength() {
        return length;
    }
    public void setLength(float length) {
        this.length = length;
    }
    public boolean isReleased() {
        return isReleased;
    }
    public void setReleased(boolean isReleased) {
        this.isReleased = isReleased;
    }
    public Fish getFish() {
        return fish;
    }
    public void setFish(Fish fish) {
        this.fish = fish;
    }
    public Biometry getBiometry() {
        return biometry;
    }
    public void setBiometry(Biometry biometry) {
        this.biometry = biometry;
    }
    public FishingMethods getFishingMethod() {
        return fishingMethod;
    }
    public void setFishingMethod(FishingMethods fishingMethod) {
        this.fishingMethod = fishingMethod;
    }
    public Fishery getFishery() {
        return fishery;
    }
    public void setFishery(Fishery fishery) {
        this.fishery = fishery;
    }

}
