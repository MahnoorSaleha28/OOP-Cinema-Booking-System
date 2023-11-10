package com.CinemaProject;
import java.util.ArrayList;
import java.util.Scanner;
public class Admin extends Person{
    Scanner input = new Scanner(System.in);
    private int adminId;
    private String adminPassword;
    private int adminIdInput;
    private String adminPasswordInput;
    private ArrayList<MoviesList> movieList = new ArrayList<>();


    public Admin(long CNIC, String name, long phoneNumber, String email, int adminId,
                 String adminPassword, ArrayList<Movie> movieList) {
        super(CNIC, name, phoneNumber, email);
        this.adminId = adminId;
        this.adminPassword = adminPassword;
        this.movieList = new ArrayList<>();
    }

    public Admin(int adminId, String adminPassword) {
        this.adminId = adminId;
        this.adminPassword = adminPassword;
        this.movieList = new ArrayList<>();
    }
    public Admin(){

    }


    @Override
    public void getDetails() {
        System.out.println("Enter id: ");
        adminIdInput = input.nextInt();
        System.out.println("Enter password: ");
        input.nextLine();
        adminPasswordInput = input.nextLine();
    }

    public void adminOptions(){
            System.out.println("Select your choice: ");
            System.out.println("Press 1 to add a movie...");
            System.out.println("Press 2 to remove a movie...");
            System.out.println("Press 3 to change password...");
            System.out.println("Press 4 to exit...");

            int adminChoice = input.nextInt();

            if(adminChoice == 1){
                addMovie();
            } else if (adminChoice == 2) {
                removeMovie();
            } else if (adminChoice == 3) {
                changePassword();
            } else {
                return;
            }
    }

    public void addMovie(){

        System.out.println("Enter movie name: ");
        input.nextLine();
        String movieName = input.nextLine();
        System.out.println("Enter start time: ");
        int startTime = input.nextInt();
        System.out.println("Enter end time: ");
        int endTime = input.nextInt();
        MoviesList movie = new MoviesList(new Time(startTime, endTime), new Movie(movieName));
        movieList.add(movie);
        System.out.println("Movie added successfully!");
    }

    public void removeMovie() {
        if (movieList == null || movieList.isEmpty()) {
            System.out.println("No movie is currently added!");
            return;
        }
        System.out.println("Which movie do you want to remove?");
        input.nextLine();
        String movieName = input.nextLine();

        for (int i = 0; i < movieList.size(); i++) {
            String currentMovie = movieList.get(i).getMovie().getMovieName();
            if (currentMovie.equals(movieName)) {
                movieList.remove(i);
                System.out.println("Movie removed successfully!");
                return;
            }
        }

        System.out.println("Movie not found!");
    }


    public void changePassword(){
        System.out.println("Enter previous password: ");
        input.nextLine();
        String oldPassword = input.nextLine();
        if(oldPassword.equals(adminPassword)){
            System.out.println("Enter new password: ");
            adminPassword = input.nextLine();
            System.out.println("Password changed successfully!");
        }
        else {
            System.out.println("Incorrect Password!");
        }
    }

    public int getAdminId() {
        return adminId;
    }

    public String getAdminPassword() {
        return adminPassword;
    }

    public ArrayList<MoviesList> getMovieList() {
        return movieList;
    }

    public int getAdminIdInput() {
        return adminIdInput;
    }

    public String getAdminPasswordInput() {
        return adminPasswordInput;
    }
}
