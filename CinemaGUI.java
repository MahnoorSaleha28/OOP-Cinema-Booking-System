package com.CinemaProject;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import java.util.ArrayList;

import static com.CinemaProject.Main.adminId;
import static com.CinemaProject.Main.getAdminPassword;


public class CinemaGUI extends Application {
        @Override
        public void start(Stage primaryStage) {
            primaryStage.setTitle("Cinema Ticket Booking System");

            TabPane tabPane = new TabPane();
            Tab adminTab = createAdminTab();
            Tab userTab = createUserTab();

            tabPane.getTabs().addAll(adminTab, userTab);

            Scene scene = new Scene(tabPane, 600, 400);
            primaryStage.setScene(scene);
            primaryStage.show();
        }

        private Tab createAdminTab() {
            Tab tab = new Tab("Admin");
            GridPane gridPane = new GridPane();
            gridPane.setHgap(10);
            gridPane.setVgap(10);

            Label adminIdLabel = new Label("Admin ID:");
            TextField adminIdField = new TextField();
            Label adminPasswordLabel = new Label("Password:");
            PasswordField adminPasswordField = new PasswordField();
            Button loginButton = new Button("Login");

            gridPane.add(adminIdLabel, 0, 0);
            gridPane.add(adminIdField, 1, 0);
            gridPane.add(adminPasswordLabel, 0, 1);
            gridPane.add(adminPasswordField, 1, 1);
            gridPane.add(loginButton, 1, 2);

            loginButton.setOnAction(event -> {
                int enteredAdminId = Integer.parseInt(adminIdField.getText());
                String enteredAdminPassword = adminPasswordField.getText();

                if (enteredAdminId == adminId && enteredAdminPassword.equals(getAdminPassword())) {
                    Admin admin = new Admin();
                    admin.adminOptions();
                } else {
                    showErrorAlert("Invalid Admin Credentials", "Please enter valid admin credentials.");
                }
            });

            tab.setContent(gridPane);
            return tab;
        }

        private Tab createUserTab() {
            Tab tab = new Tab("User");
            GridPane gridPane = new GridPane();
            gridPane.setHgap(10);
            gridPane.setVgap(10);

            Label cnicLabel = new Label("CNIC:");
            TextField cnicField = new TextField();
            Label nameLabel = new Label("Name:");
            TextField nameField = new TextField();
            Button submitButton = new Button("Submit");

            gridPane.add(cnicLabel, 0, 0);
            gridPane.add(cnicField, 1, 0);
            gridPane.add(nameLabel, 0, 1);
            gridPane.add(nameField, 1, 1);
            gridPane.add(submitButton, 1, 2);

            submitButton.setOnAction(event -> {
                long cnic = Long.parseLong(cnicField.getText());
                String name = nameField.getText();

                User user = new User(cnic, name, 0, ""); // Assuming default values for phone number and email
                user.userOptions(new Admin(), new Ticket(), new Time(), new Movie());
            });

            tab.setContent(gridPane);
            return tab;
        }

        private void showErrorAlert(String title, String message) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle(title);
            alert.setContentText(message);
            alert.showAndWait();
        }
}
