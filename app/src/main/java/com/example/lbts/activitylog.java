package com.example.lbts;

public class activitylog {
    private String id;
    private String timeStamp;
    private String activityDescription;
    private String type;

    public activitylog(String timeStamp, String activityDescription, String type) {
        this.timeStamp = timeStamp;
        this.activityDescription = activityDescription;
        this.type = type;
    }

    public activitylog(String id, String timeStamp, String activityDescription, String type) {
        this.id = id;
        this.timeStamp = timeStamp;
        this.activityDescription = activityDescription;
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public String getActivityDescription() {
        return activityDescription;
    }

    public String getTimeStamp() {
        return timeStamp;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setTimeStamp(String timeStamp) {
        this.timeStamp = timeStamp;
    }

    public void setActivityDescription(String activityDescription) {
        this.activityDescription = activityDescription;
    }

    public void setType(String type) {
        this.type = type;
    }
}
