package br.edu.unifei.ecot12.fishery;

import java.util.Date;
import java.util.ArrayList;
import java.util.List;

public class Fishery {

    private int idFishery;
    private Date startHourDate;
    private String goal;

    private Fisherman fisherman;
    private Local location;
    private ScoreStrategy scoreStrategy;
    private Weather weather;
    private List<Ship> ships;
    private List<FishingMethods> fishingMethods;
    private List<Capture> captures;

    public Fishery(int idFishery, Date startHourDate, String goal, Fisherman fisherman, Local location,
                   ScoreStrategy scoreStrategy, Weather weather) {
        this.idFishery = idFishery;
        this.startHourDate = startHourDate;
        this.goal = goal;
        this.location = location;
        this.scoreStrategy = scoreStrategy;
        this.weather = weather;
        this.ships = new ArrayList<>();
        this.fishingMethods = new ArrayList<>();
        this.captures = new ArrayList<>();
    }

    public void finishFishery() {
        System.out.println("Fishery " + this.idFishery + " has ended.");
    }

    public void generateReport() {
        System.out.println("Generating report for Fishery " + this.idFishery + ".");
    }

    public float calculateTotalScore() {
        if (scoreStrategy == null) {
            System.out.println("Error: No score strategy configurated.");
            return 0.0f;
        }
        return this.scoreStrategy.calculateScore(this.captures); 
    }

    public void registerCapture(Capture capture) {
        if (capture != null && !this.captures.contains(capture)) {
            this.captures.add(capture);
            System.out.println("Capture #" + capture.getIdCapture() + " registered in fishery #" + this.idFishery + ".");
        } else {
            System.out.println("Error: Null capture or had already been registered in #" + this.idFishery + ".");
        }
    }

   public void addShip(Ship ship) {
        if (ship != null && !this.ships.contains(ship)) {
            this.ships.add(ship);
            System.out.println("Ship '" + ship.getName() + "' added to the fishery  #" + this.idFishery + ".");
        } else {
            System.out.println("Warning: Null ship or this ship had already been registered.");
        }
    }


    public int getIdFishery() {
        return idFishery;
    }
    public void setIdFishery(int idFishery) {
        this.idFishery = idFishery;
    }
    public Date getStartHourDate() {
        return startHourDate;
    }
    public void setStartHourDate(Date startHourDate) {
        this.startHourDate = startHourDate;
    }
    public String getGoal() {
        return goal;
    }
    public void setGoal(String goal) {
        this.goal = goal;
    }
    public Fisherman getFisherman() {
        return fisherman;
    }
    public void setFisherman(Fisherman fisherman) {
        this.fisherman = fisherman;
    }
    public Local getLocation() {
        return location;
    }
    public void setLocation(Local location) {
        this.location = location;
    }
    public ScoreStrategy getScoreStrategy() {
        return scoreStrategy;
    }
    public void setScoreStrategy(ScoreStrategy scoreStrategy) {
        this.scoreStrategy = scoreStrategy;
    }
    public Weather getWeather() {
        return weather;
    }
    public void setWeather(Weather weather) {
        this.weather = weather;
    }
    public List<Ship> getShips() {
        return ships;
    }
    public void setShips(List<Ship> ships) {
        this.ships = ships;
    }
    public List<FishingMethods> getFishingMethods() {
        return fishingMethods;
    }
    public void setFishingMethods(List<FishingMethods> fishingMethods) {
        this.fishingMethods = fishingMethods;
    }
    public List<Capture> getCaptures() {
        return captures;
    }
    public void setCaptures(List<Capture> captures) {
        this.captures = captures;
    }

}
