package br.edu.unifei.ecot12.fishery;

import java.util.ArrayList;
import java.util.List;
import java.util.Date;

public class Fisherman {

    private int idFisherman;
    private String name;
    private String email;
    private Date birthDate;
    private Date fishing;
    private int totalScore;

    private License license;
    private Stock inventory;
    private List<Fishery> fisheriesDone;
    private List<LogBook> logbooks;
    private List<Reward> rewards;

    public Fisherman(int idFisherman, String name, String email, Date birthDate) {
        this.idFisherman = idFisherman;
        this.name = name;
        this.email = email;
        this.birthDate = birthDate;
        this.totalScore = 0;

        this.fisheriesDone = new ArrayList<>();
        this.logbooks = new ArrayList<>();
        this.rewards = new ArrayList<>();

        this.inventory = new Stock(idFisherman, email, idFisherman, this, null);
    }

    public Fishery startFishery() {
        if (this.license != null && this.license.checkValidate()) {
            System.out.println(this.name + " iniciated a fishery.");
            Fishery newFishery = new Fishery(idFisherman, fishing, email, this, null, null, null);
            this.fisheriesDone.add(newFishery);
            return newFishery;
        } else {
            System.out.println("Error: " + this.name + " cannot fish without a license.");
            return null;
        }
    }

    public boolean registerCapture(Fish fish, float weight, float length, FishingMethods fishingMethod, Fishery fishery) {
        if (this.fisheriesDone.contains(fishery)) {
            Capture novaCaptura = new Capture(idFisherman, birthDate, length, length, false, fish, null, fishingMethod, fishery);
            if (novaCaptura.validateCapture()) {
                fishery.registerCapture(novaCaptura);
                System.out.println(this.name + " registrou captura válida de " + fish.getPopularName() + ".");
                return true;
            } else {
                System.out.println("Aviso: Captura de " + fish.getPopularName() + " é inválida/ilegal e deve ser solta.");
                return false;
            }
        } else {
            System.out.println("Erro: O pescador " + this.name + " não está ativo nesta pescaria.");
            return false;
        }
    }

    public void updateScore(int score) {
        this.totalScore += score;
        System.out.println(this.name + "'s total score updated to: " + this.totalScore);
    }

    public void viewRanking() {
        System.out.println("Ranking of " + this.name + ": Total Score = " + this.totalScore);
    }

    public int getIdFisherman() {
        return idFisherman;
    }

    public void setIdFisherman(int idFisherman) {
        this.idFisherman = idFisherman;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Date getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(Date birthDate) {
        this.birthDate = birthDate;
    }

    public int getTotalScore() {
        return totalScore;
    }

    public void setTotalScore(int totalScore) {
        this.totalScore = totalScore;
    }

    public License getLicense() {
        return license;
    }

    public void setLicense(License license) {
        this.license = license;
    }

    public Stock getInventory() {
        return inventory;
    }

    public void setInventory(Stock inventory) {
        this.inventory = inventory;
    }

    public List<Fishery> getFisheriesDone() {
        return fisheriesDone;
    }

    public List<LogBook> getLogbooks() {
        return logbooks;
    }

    public List<Reward> getRewards() {
        return rewards;
    }

    public void addReward(Reward reward) {
        this.rewards.add(reward);
    }

}
