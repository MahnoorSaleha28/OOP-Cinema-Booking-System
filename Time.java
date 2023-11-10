package com.CinemaProject;

public class Time {
    private int startTime;
    private int endTime;

    public Time() {
    }

    public Time(int startTime, int endTime) {
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public int getStartTime() {
        return startTime;
    }

    public int getEndTime() {
        return endTime;
    }
}
