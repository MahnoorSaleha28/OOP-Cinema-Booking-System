package com.CinemaProject;

import java.util.ArrayList;
import java.util.Scanner;

public class User extends Person {
    Scanner input = new Scanner(System.in);
    private ArrayList<Ticket> bookedTickets;
    String userMovie;

    public User(long CNIC, String name, long phoneNumber, String email, ArrayList<Ticket> bookedTickets) {
        super(CNIC, name, phoneNumber, email);
        this.bookedTickets = bookedTickets;
    }

    public User() {

    }

    public User(long CNIC, String name, int i, String s) {
    }

    public void userOptions(Admin admin, Ticket ticket, Time time, Movie movie) {
        System.out.println("Press 1 to view available movies...");
        System.out.println("Press 2 to book a ticket...");
        System.out.println("Press 3 to cancel a ticket...");
        System.out.println("Press 4 to exit...");
        int userChoice = input.nextInt();
        if (userChoice == 1) {
            if (admin.getMovieList() != null && !admin.getMovieList().isEmpty()) {
                viewMovieList(admin, ticket, time, movie);
            } else {
                System.out.println("No movies available right now!");
            }
        } else if (userChoice == 2) {
            bookTicket(ticket.getTicketId(), ticket.getSeatNum(),
                    new Time(time.getStartTime(), time.getEndTime()),
                    new Movie(movie.getMovieName()), admin);
        } else if (userChoice == 3) {
            System.out.println("Enter ticket ID to cancel: ");
            int cancelTicketId = input.nextInt();
            System.out.println("Enter seat number to cancel: ");
            int cancelSeatNum = input.nextInt();
            cancelTicket(cancelTicketId, cancelSeatNum);
        }
        else {
            return;
        }
    }

    @Override
    public void getDetails() {
        System.out.println("Enter your CNIC: ");
        long CNIC = input.nextLong();
        System.out.println("Enter your name: ");
        input.nextLine();
        String name = input.nextLine();
        System.out.println("Enter your phone number: ");
        long phoneNumber = input.nextLong();
        System.out.println("Enter your email: ");
        input.nextLine();
        String email = input.nextLine();
        this.setCNIC(CNIC);
        this.setName(name);
        this.setPhoneNumber(phoneNumber);
        this.setEmail(email);
        this.setBookedTickets(new ArrayList<>());
    }

    public void viewMovieList(Admin admin, Ticket ticket, Time time, Movie movie) {
        ArrayList<MoviesList> movieList = admin.getMovieList();
        System.out.println("Available Movies are: ");
        for (int i = 0; i < movieList.size(); i++) {
            System.out.println("Movie Name: " + movieList.get(i).getMovie().getMovieName());
            System.out.println("Start Time: " + movieList.get(i).getTime().getStartTime());
            System.out.println("End Time: " + movieList.get(i).getTime().getEndTime());
        }
        System.out.println();
        System.out.println("Do you want to book a ticket? ");
        System.out.println("(press 1 if yes, press 2 if no)");
        int bookChoice = input.nextInt();
        if (bookChoice == 1) {
            bookTicket(ticket.getTicketId(), ticket.getSeatNum(),
                    new Time(time.getStartTime(), time.getEndTime()),
                    new Movie(movie.getMovieName()), admin);
        } else {
            return;
        }
    }

    public void bookTicket(int ticketId, int seatNum, Time time, Movie movieName, Admin admin) {
        System.out.println("Choose A Movie... ");
        input.nextLine();
        System.out.println("Enter movie name: ");
        userMovie = input.nextLine();
        boolean movieFound = false;

        for (int i = 0; i < admin.getMovieList().size(); i++) {
            String adminMovieName = admin.getMovieList().get(i).getMovie().getMovieName();

            if (userMovie.equalsIgnoreCase(adminMovieName)) {
                Ticket ticket = new Ticket(ticketId, seatNum, new MoviesList(time,
                        new Movie(movieName.getMovieName())));
                bookedTickets.add(ticket);
                System.out.println("Ticket booked successfully!");
                ticketId++;
                seatNum++;
                System.out.println("Your ticket ID is: " + ticketId);
                System.out.println("Your seat number is: " + seatNum);
                movieFound = true;
                break;
            }
        }

        if (!movieFound) {
            System.out.println("Entered movie is not available right now!");
        }
    }

    public void cancelTicket(int ticketId, int seatNum) {
        int removeIndex = -1;

        for (int i = 0; i < bookedTickets.size(); i++) {
            Ticket ticket = bookedTickets.get(i);
            if (ticket.getTicketId() == ticketId && ticket.getSeatNum() == seatNum) {
                removeIndex = i;
                break;
            }
        }
        if (removeIndex != -1) {
            bookedTickets.remove(removeIndex);
            System.out.println("Ticket cancelled successfully!");
        } else {
            System.out.println("Ticket not found. Cancellation unsuccessful.");
        }
    }

    public void setBookedTickets(ArrayList<Ticket> bookedTickets) {
        this.bookedTickets = bookedTickets;
    }

    public ArrayList<Ticket> getBookedTickets() {
        return bookedTickets;
    }
}