package com.queuectl.models;

public class Job {
    public String id;
    public String command;
    public String state;
    public int attempts;
    public int maxRetries;

    public Job(String id, String command, String state, int attempts, int maxRetries) {
        this.id = id;
        this.command = command;
        this.state = state;
        this.attempts = attempts;
        this.maxRetries = maxRetries;
    }
}
