package com.jobtracker.jobtracker;

public class WelcomeResponse {

    private String message;
    private String project;

    public WelcomeResponse(String message, String project) {
        this.message = message;
        this.project = project;
    }

    public String getMessage() {
        return message;
    }

    public String getProject() {
        return project;
    }
}
