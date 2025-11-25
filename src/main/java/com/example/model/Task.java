package com.example.model;

import io.quarkus.mongodb.panache.PanacheMongoEntity;


public class Task extends PanacheMongoEntity {

    private String title;
    private String description;
    private boolean done;
    private String date;

    public Task(String title, String description, boolean done, String date) {
        this.title = title;
        this.description = description;
        this.done = done;
        this.date = date;
    }
    public Task(){}

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public boolean isDone() {
        return done;
    }

    public void setDone(boolean done) {
        this.done = done;
    }
    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }


}
