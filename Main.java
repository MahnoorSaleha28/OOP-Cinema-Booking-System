package com.CinemaProject;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static final int adminId = 123;
    private static String adminPassword = "admin";
    private static int ticketId = 0;
    private static int seatNum = 0;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        User user = new User();
        Admin admin = new Admin(adminId, adminPassword);
        Time time = new Time();
        Movie movie = new Movie();
        MoviesList moviesList = new MoviesList();
        Ticket ticket = new Ticket(ticketId, seatNum, moviesList);

        System.out.println("Welcome to Cinema Ticket Booking System!");
    do {
        System.out.println("Press 1 if you are a customer...");
        System.out.println("Press 2 for admin login...");
        System.out.println("Press 3 to exit...");


        int userChoice = input.nextInt();
        if (userChoice == 1) {
            user.getDetails();
            user.userOptions(admin, ticket, time, movie);

        } else if (userChoice == 2) {
            admin.getDetails();
            if (admin.getAdminIdInput() == adminId && admin.getAdminPasswordInput().equals(adminPassword)) {
                admin.adminOptions();
                adminPassword = admin.getAdminPassword();
            } else {
                System.out.println("Wrong ID or Password!");
                return;
            }

        } else {
            break;
        }
    }
    while (true);
    }

    public static String getAdminPassword() {
        return adminPassword;
    }
}
