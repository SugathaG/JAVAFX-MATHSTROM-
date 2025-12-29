package com.mathstorm.ui;

import com.mathstorm.database.UserDAO;
import com.mathstorm.model.User;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LoginScreen {
    private Stage stage;
    private UserDAO userDAO;
    
    public LoginScreen(Stage stage) {
        this.stage = stage;
        this.userDAO = new UserDAO();
    }
    
    public Scene createScene() {
        VBox root = new VBox(25);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(50));
        root.setStyle("-fx-background: linear-gradient(to bottom, #1a1a2e, #16213e);");
        
        Label title = new Label("⚡ MATH STORM ⚡");
        title.setStyle("-fx-font-size: 42px; -fx-font-weight: bold; -fx-text-fill: #4ecdc4;");
        
        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");
        usernameField.setMaxWidth(250);
        usernameField.setStyle("-fx-font-size: 16px; -fx-background-radius: 20; -fx-padding: 10;");
        
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        passwordField.setMaxWidth(250);
        passwordField.setStyle("-fx-font-size: 16px; -fx-background-radius: 20; -fx-padding: 10;");
        
        Button loginBtn = new Button("LOGIN");
        loginBtn.setStyle("-fx-background-color: #4ecdc4; -fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold; -fx-background-radius: 25;");
        loginBtn.setPrefWidth(120);
        loginBtn.setPrefHeight(40);
        
        Button registerBtn = new Button("REGISTER");
        registerBtn.setStyle("-fx-background-color: #ff6b6b; -fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold; -fx-background-radius: 25;");
        registerBtn.setPrefWidth(120);
        registerBtn.setPrefHeight(40);
        
        Label messageLabel = new Label();
        messageLabel.setStyle("-fx-text-fill: #ff6b6b; -fx-font-size: 14px; -fx-font-weight: bold;");
        
        loginBtn.setOnAction(e -> {
            String username = usernameField.getText();
            String password = passwordField.getText();
            
            if (username.isEmpty() || password.isEmpty()) {
                messageLabel.setText("Please fill all fields");
                return;
            }
            
            User user = userDAO.authenticateUser(username, password);
            if (user != null) {
                GameScreen gameScreen = new GameScreen(stage, user);
                stage.setScene(gameScreen.createScene());
            } else {
                messageLabel.setText("Invalid credentials");
            }
        });
        
        registerBtn.setOnAction(e -> {
            String username = usernameField.getText();
            String password = passwordField.getText();
            
            if (username.isEmpty() || password.isEmpty()) {
                messageLabel.setText("Please fill all fields");
                return;
            }
            
            User newUser = new User(username, password);
            if (userDAO.createUser(newUser)) {
                messageLabel.setText("Registration successful! Please login.");
                messageLabel.setStyle("-fx-text-fill: #27ae60;");
            } else {
                messageLabel.setText("Username already exists");
            }
        });
        
        root.getChildren().addAll(title, usernameField, passwordField, loginBtn, registerBtn, messageLabel);
        return new Scene(root, 400, 500);
    }
}