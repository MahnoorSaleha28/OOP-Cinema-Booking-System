package com.CinemaProject;

public class MoviesList {
    private Time time;
    private Movie movie;

    public MoviesList(Time time, Movie movie) {
        this.time = time;
        this.movie = movie;
    }

    public MoviesList() {
    }

    public Time getTime() {
        return time;
    }

    public Movie getMovie() {
        return movie;
    }
}


