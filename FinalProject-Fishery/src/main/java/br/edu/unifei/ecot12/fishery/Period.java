package br.edu.unifei.ecot12.fishery;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Period {
    
    private int idPeriod;
    private Date StartDate;
    private Date deadlineDate;

    private List<Local> location;

    public Period(int idPeriod, Date StartDate, Date deadlineDate) {
        this.idPeriod = idPeriod;
        this.StartDate = StartDate;
        this.deadlineDate = deadlineDate;
        this.location = new ArrayList<>();
    }

    public void issueAlert(Weather weather) {
        if(weather.getRainProbability() > 0.7f) {
            System.out.println("High rain probability during the period! Fishermen should be cautious.");
        } else {
            System.out.println("Weather conditions are favorable during the period " + this.idPeriod + ".");
        }
    }

    public int getIdPeriod() {
        return idPeriod;
    }
    public void setIdPeriod(int idPeriod) {
        this.idPeriod = idPeriod;
    }
    public Date getStartDate() {
        return StartDate;
    }
    public void setStartDate(Date StartDate) {
        this.StartDate = StartDate;
    }
    public Date getDeadlineDate() {
        return deadlineDate;
    }
    public void setDeadlineDate(Date deadlineDate) {
        this.deadlineDate = deadlineDate;
    }
    public List<Local> getLocation() {
        return location;
    }
    public void setLocation(List<Local> location) {
        this.location = location;
    }

}
