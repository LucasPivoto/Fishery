package br.edu.unifei.ecot12.fishery;

import java.util.ArrayList;
import java.util.List;

public class Fish {

    private int idFish;
    private String popularName;
    private String scientificName;
    private float minSizeOfCapture;

    private List<Capture> captures;

    public Fish(int idFish, String popularName, String scientificName, float minSizeOfCapture) {
        this.idFish = idFish;
        this.popularName = popularName;
        this.scientificName = scientificName;
        this.minSizeOfCapture = minSizeOfCapture;
        this.captures = new ArrayList<>();
    }

    public void addCapture(Capture capture) {
        this.captures.add(capture);
    }

    public int getIdFish() {
        return idFish;
    }
    public void setIdFish(int idFish) {
        this.idFish = idFish;
    }
    public String getPopularName() {
        return popularName;
    }
    public void setPopularName(String popularName) {
        this.popularName = popularName;
    }
    public String getScientificName() {
        return scientificName;
    }
    public void setScientificName(String scientificName) {
        this.scientificName = scientificName;
    }
    public float getMinSizeOfCapture() {
        return minSizeOfCapture;
    }
    public void setMinSizeOfCapture(float minSizeOfCapture) {
        this.minSizeOfCapture = minSizeOfCapture;
    }
    public List<Capture> getCaptures() {
        return captures;
    }
    public void setCaptures(List<Capture> captures) {
        this.captures = captures;
    }

}
