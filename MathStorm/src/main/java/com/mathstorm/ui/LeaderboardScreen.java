package com.mathstorm.ui;

import com.mathstorm.database.UserDAO;
import com.mathstorm.model.User;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.List;

public class LeaderboardScreen {
    private Stage stage;
    private User currentUser;
    private GameScreen gameScreen;
    private UserDAO userDAO;
    
    public LeaderboardScreen(Stage stage, User currentUser, GameScreen gameScreen) {
        this.stage = stage;
        this.currentUser = currentUser;
        this.gameScreen = gameScreen;
        this.userDAO = new UserDAO();
    }
    
    public Scene createScene() {
        VBox root = new VBox(20);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background: linear-gradient(to bottom, #1a1a2e, #16213e);");
        
        Label title = new Label("🏆 LEADERBOARD 🏆");
        title.setStyle("-fx-font-size: 32px; -fx-font-weight: bold; -fx-text-fill: #4ecdc4;");
        
        List<User> topUsers = userDAO.getTopScores(10);
        
        for (int i = 0; i < topUsers.size(); i++) {
            User user = topUsers.get(i);
            String rank = (i + 1) + ".";
            
            Label userLabel = new Label(String.format("%-3s %-15s %d", 
                rank, user.getUsername(), user.getHighScore()));
            userLabel.setStyle("-fx-font-size: 18px; -fx-text-fill: #ffffff; -fx-font-family: monospace; -fx-padding: 5;");
            
            if (user.getUsername().equals(currentUser.getUsername())) {
                userLabel.setStyle("-fx-font-size: 18px; -fx-text-fill: #ffaa00; -fx-font-family: monospace; -fx-font-weight: bold; -fx-background-color: rgba(255,170,0,0.2); -fx-background-radius: 10; -fx-padding: 8;");
            }
            
            root.getChildren().add(userLabel);
        }
        
        Button backBtn = new Button("New Game");
        backBtn.setStyle("-fx-background-color: #4ecdc4; -fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold; -fx-background-radius: 20;");
        backBtn.setPrefWidth(140);
        backBtn.setPrefHeight(40);
        backBtn.setOnAction(e -> {
            stage.setScene(gameScreen.createScene());
        });
        
        Button mainMenuBtn = new Button("Main Menu");
        mainMenuBtn.setStyle("-fx-background-color: #ff6b6b; -fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold; -fx-background-radius: 20;");
        mainMenuBtn.setPrefWidth(140);
        mainMenuBtn.setPrefHeight(40);
        mainMenuBtn.setOnAction(e -> {
            LoginScreen loginScreen = new LoginScreen(stage);
            stage.setScene(loginScreen.createScene());
        });
        
        root.getChildren().addAll(title);
        if (topUsers.isEmpty()) {
            Label noScores = new Label("No scores yet! Be the first to play!");
            noScores.setStyle("-fx-font-size: 18px; -fx-text-fill: #ffffff;");
            root.getChildren().add(noScores);
        }
        root.getChildren().addAll(backBtn, mainMenuBtn);
        
        return new Scene(root, 500, 600);
    }
}