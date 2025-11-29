package br.edu.unifei.ecot12.fishery;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class LogBook {

    private int idLogBook;
    private Fisherman fisherman;
    private String title;
    private String content;
    private Date register_date;
    private List<LogBook> logbooks;

    public LogBook(Fisherman fisherman, LogBook logbooks) {
        this.fisherman = fisherman;
        this.logbooks = new ArrayList<LogBook>();
    }

    public void addEntry(String title, String content, Date register_date) {
        this.title = title;
        this.content = content;
        this.register_date = register_date;
        logbooks.add(this);
        System.out.println("New logbook entry written: " + title);
    }

    public void viewEntries() {
        for(LogBook logbook : logbooks) {
            System.out.println("Title: " + logbook.getTitle());
            System.out.println("Content: " + logbook.getContent());
            System.out.println("Date: " + logbook.getRegister_date());
            System.out.println("-----------------------");
        }
    }

    public int getIdLogBook() {
        return idLogBook;
    }
    public void setIdLogBook(int idLogBook) {
        this.idLogBook = idLogBook;
    }
    public Fisherman getFisherman() {
        return fisherman;
    }
    public void setFisherman(Fisherman fisherman) {
        this.fisherman = fisherman;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getContent() {
        return content;
    }
    public void setContent(String content) {
        this.content = content;
    }
    public Date getRegister_date() {
        return register_date;
    }
    public void setRegister_date(Date register_date) {
        this.register_date = register_date;
    }
    public List<LogBook> getLogbooks() {
        return logbooks;
    }
    public void setLogbooks(List<LogBook> logbooks) {
        this.logbooks = logbooks;
    }

}
