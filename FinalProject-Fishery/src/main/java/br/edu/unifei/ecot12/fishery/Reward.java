package br.edu.unifei.ecot12.fishery;

import java.util.ArrayList;
import java.util.List;

public class Reward {

    private int idReward;
    private String name;
    private String description;
    private float value;
    private boolean hadWon;
    private List<Fisherman> claimedBy;

    public Reward(int idReward, String name, String description, float value) {
        this.idReward = idReward;
        this.name = name;
        this.description = description;
        this.value = value;
        this.claimedBy = new ArrayList<>();
    }

    public void claimReward(Fisherman fisherman) {
        this.claimedBy.add(fisherman);
        System.out.println(fisherman.getName() + " claimed the reward: " + this.name);
    }

    public void showDetails() {
        System.out.println("Reward ID: " + this.idReward);
        System.out.println("Name: " + this.name);
        System.out.println("Description: " + this.description);
        System.out.println("Value: " + this.value);
    }

    public int getIdReward() {
        return idReward;
    }
    public void setIdReward(int idReward) {
        this.idReward = idReward;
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
    public boolean isHadWon() {
        return hadWon;
    }
    public void setHadWon(boolean hadWon) {
        this.hadWon = hadWon;
    }
    public List<Fisherman> getClaimedBy() {
        return claimedBy;
    }
    public void setClaimedBy(List<Fisherman> claimedBy) {
        this.claimedBy = claimedBy;
    }

}
