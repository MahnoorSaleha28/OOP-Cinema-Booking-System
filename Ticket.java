package com.CinemaProject;

public class Ticket {
    private int ticketId;
    private int seatNum;
    private MoviesList movie;

    public Ticket(int ticketId, int seatNum, MoviesList movie) {
        this.ticketId = ticketId;
        this.seatNum = seatNum;
        this.movie = movie;
    }

    public Ticket() {

    }

    public int getTicketId() {
        return ticketId;
    }

    public int getSeatNum() {
        return seatNum;
    }


    public MoviesList getMovie() {
        return movie;
    }
}
