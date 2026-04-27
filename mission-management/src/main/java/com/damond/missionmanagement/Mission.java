package com.damond.missionmanagement;

public class Mission {

    private int id;
    private String name;
    private String description;
    private String location;
    private String time;
    private String status;

    public Mission(int id, String name, String description, String location, String time) {
        this.id          = id;
        this.name        = name;
        this.description = description;
        this.location    = location;
        this.time        = time;
        this.status      = "Pending";
    }

    public int    getId()          { return id; }
    public String getName()        { return name; }
    public String getDescription() { return description; }
    public String getLocation()    { return location; }
    public String getTime()        { return time; }
    public String getStatus()      { return status; }

    public void setName(String name)               { this.name        = name; }
    public void setDescription(String description) { this.description = description; }
    public void setLocation(String location)       { this.location    = location; }
    public void setTime(String time)               { this.time        = time; }
    public void setStatus(String status)           { this.status      = status; }

    @Override
    public String toString() {
        return String.format("[ID: %d] %-20s | Location: %-15s | Time: %-10s | Status: %s",
                id, name, location, time, status);
    }
}