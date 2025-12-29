package com.mathstorm.ui;

import com.mathstorm.database.UserDAO;
import com.mathstorm.model.MathProblem;
import com.mathstorm.model.User;
import javafx.animation.AnimationTimer;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class GameScreen {
    private Stage stage;
    private User user;
    private UserDAO userDAO;
    private List<FallingProblem> problems;
    private Pane gameArea;
    private TextField answerField;
    private Label scoreLabel, comboLabel, gameOverLabel;
    private int score = 0;
    private int combo = 1;
    private AnimationTimer gameTimer;
    private long lastProblemTime = 0;
    private double fallSpeed = 1.0;
    private boolean gameOver = false;
    private int difficulty = 1;
    private int problemsSolved = 0;
    private static final double GAME_HEIGHT = 400;
    
    public GameScreen(Stage stage, User user) {
        this.stage = stage;
        this.user = user;
        this.userDAO = new UserDAO();
        this.problems = new ArrayList<>();
    }
    
    private static class FallingProblem {
        MathProblem problem;
        Label label;
        double yPosition;
        
        FallingProblem(MathProblem problem, Label label) {
            this.problem = problem;
            this.label = label;
            this.yPosition = 0;
        }
    }
    
    public Scene createScene() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background: linear-gradient(to bottom, #1a1a2e, #16213e);");
        
        // Top panel with better styling
        HBox topPanel = new HBox(30);
        topPanel.setAlignment(Pos.CENTER);
        topPanel.setPadding(new Insets(15));
        topPanel.setStyle("-fx-background-color: rgba(0,0,0,0.3); -fx-background-radius: 10;");
        
        scoreLabel = new Label("Score: 0");
        scoreLabel.setStyle("-fx-text-fill: #00ff88; -fx-font-size: 20px; -fx-font-weight: bold;");
        
        comboLabel = new Label("Combo: x1");
        comboLabel.setStyle("-fx-text-fill: #ffaa00; -fx-font-size: 20px; -fx-font-weight: bold;");
        
        Label difficultyLabel = new Label("Level: 1");
        difficultyLabel.setStyle("-fx-text-fill: #ff6b6b; -fx-font-size: 16px; -fx-font-weight: bold;");
        
        Button leaderboardBtn = new Button("Leaderboard");
        leaderboardBtn.setStyle("-fx-background-color: #4ecdc4; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 20;");
        leaderboardBtn.setOnAction(e -> showLeaderboard());
        
        Button logoutBtn = new Button("Logout");
        logoutBtn.setStyle("-fx-background-color: #ff6b6b; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 20;");
        logoutBtn.setOnAction(e -> logout());
        
        topPanel.getChildren().addAll(scoreLabel, comboLabel, difficultyLabel, leaderboardBtn, logoutBtn);
        
        // Game area - using Pane for absolute positioning
        gameArea = new Pane();
        gameArea.setPrefHeight(GAME_HEIGHT);
        gameArea.setStyle("-fx-background-color: rgba(0,0,0,0.2); -fx-border-color: #4ecdc4; -fx-border-width: 2; -fx-border-radius: 10;");
        
        // Game over label (initially hidden)
        gameOverLabel = new Label("GAME OVER!");
        gameOverLabel.setStyle("-fx-text-fill: #ff6b6b; -fx-font-size: 48px; -fx-font-weight: bold;");
        gameOverLabel.setVisible(false);
        gameOverLabel.setLayoutX(250);
        gameOverLabel.setLayoutY(150);
        gameArea.getChildren().add(gameOverLabel);
        
        // Bottom panel with answer box and submit button
        VBox bottomPanel = new VBox(15);
        bottomPanel.setAlignment(Pos.CENTER);
        bottomPanel.setPadding(new Insets(20));
        bottomPanel.setStyle("-fx-background-color: rgba(0,0,0,0.3); -fx-background-radius: 10;");
        
        Label instructionLabel = new Label("Answer the falling questions before they reach the bottom!");
        instructionLabel.setStyle("-fx-text-fill: #ffffff; -fx-font-size: 14px;");
        
        // Answer input area with text field and submit button
        HBox answerBox = new HBox(10);
        answerBox.setAlignment(Pos.CENTER);
        
        answerField = new TextField();
        answerField.setPromptText("Type your answer here");
        answerField.setPrefWidth(200);
        answerField.setStyle("-fx-font-size: 18px; -fx-background-radius: 15; -fx-padding: 10;");
        answerField.setOnAction(e -> checkAnswer());
        
        Button submitBtn = new Button("SUBMIT");
        submitBtn.setStyle("-fx-background-color: #00ff88; -fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold; -fx-background-radius: 15;");
        submitBtn.setPrefWidth(100);
        submitBtn.setPrefHeight(40);
        submitBtn.setOnAction(e -> checkAnswer());
        
        answerBox.getChildren().addAll(answerField, submitBtn);
        bottomPanel.getChildren().addAll(instructionLabel, answerBox);
        
        root.setTop(topPanel);
        root.setCenter(gameArea);
        root.setBottom(bottomPanel);
        
        startGame();
        
        return new Scene(root, 800, 650);
    }
    
    private void startGame() {
        gameTimer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                if (gameOver) return;
                
                // Add new problem only if no problems exist
                if (problems.isEmpty() && now - lastProblemTime > 2_000_000_000L) {
                    addNewProblem(false);
                    lastProblemTime = now;
                }
                
                // Move problems down and check for game over
                updateProblems();
            }
        };
        gameTimer.start();
        
        // Add first problem after a short delay
        lastProblemTime = System.nanoTime() - 1_500_000_000L;
    }
    
    private void addNewProblem(boolean isLightning) {
        if (gameOver) return;
        
        MathProblem problem = new MathProblem(isLightning, difficulty);
        
        Label problemLabel = new Label(problem.getProblemText());
        problemLabel.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        
        if (isLightning) {
            problemLabel.setStyle("-fx-text-fill: #ffffff; -fx-background-color: #ff4757; -fx-padding: 10; -fx-background-radius: 15; -fx-border-color: #ffa502; -fx-border-width: 2;");
        } else {
            problemLabel.setStyle("-fx-text-fill: #ffffff; -fx-background-color: #3742fa; -fx-padding: 10; -fx-background-radius: 15; -fx-border-color: #70a1ff; -fx-border-width: 2;");
        }
        
        // Position in center of screen
        double xPos = (800 - 150) / 2; // Center horizontally
        problemLabel.setLayoutX(xPos);
        problemLabel.setLayoutY(0);
        
        FallingProblem fallingProblem = new FallingProblem(problem, problemLabel);
        problems.add(fallingProblem);
        gameArea.getChildren().add(problemLabel);
    }
    
    private void updateProblems() {
        if (gameOver) return;
        
        Iterator<FallingProblem> iterator = problems.iterator();
        
        while (iterator.hasNext()) {
            FallingProblem fp = iterator.next();
            fp.yPosition += fallSpeed;
            fp.label.setLayoutY(fp.yPosition);
            
            // Check if problem reached the bottom
            if (fp.yPosition > GAME_HEIGHT - 50) {
                iterator.remove();
                gameArea.getChildren().remove(fp.label);
                endGame();
                return;
            }
        }
    }
    
    private void checkAnswer() {
        if (gameOver) return;
        
        String input = answerField.getText().trim();
        if (input.isEmpty() || problems.isEmpty()) return;
        
        try {
            int answer = Integer.parseInt(input);
            
            // Find the lowest falling problem to answer
            FallingProblem targetProblem = null;
            double maxY = -1;
            
            for (FallingProblem fp : problems) {
                if (fp.yPosition > maxY) {
                    maxY = fp.yPosition;
                    targetProblem = fp;
                }
            }
            
            if (targetProblem != null && answer == targetProblem.problem.getAnswer()) {
                // Correct answer
                score += 10 * combo;
                combo = Math.min(combo + 1, 10);
                fallSpeed = Math.min(fallSpeed + 0.1, 3.0); // Increase speed
                problemsSolved++;
                
                // Increase difficulty every 5 problems solved
                if (problemsSolved % 5 == 0 && difficulty < 5) {
                    difficulty++;
                    // Update difficulty label
                    for (javafx.scene.Node node : ((HBox)((BorderPane)gameArea.getParent().getParent()).getTop()).getChildren()) {
                        if (node instanceof Label && ((Label)node).getText().startsWith("Level:")) {
                            ((Label)node).setText("Level: " + difficulty);
                            break;
                        }
                    }
                }
                
                problems.remove(targetProblem);
                gameArea.getChildren().remove(targetProblem.label);
                
                scoreLabel.setText("Score: " + score);
                comboLabel.setText("Combo: x" + combo);
                
            } else {
                // Wrong answer - reset combo only (no lightning problems to maintain single question)
                combo = 1;
                comboLabel.setText("Combo: x1");
            }
            
            answerField.clear();
            
        } catch (NumberFormatException e) {
            answerField.clear();
        }
    }
    
    private void endGame() {
        gameOver = true;
        gameTimer.stop();
        
        gameOverLabel.setVisible(true);
        answerField.setDisable(true);
        
        // Save score
        saveCurrentScore();
        
        // Auto return to leaderboard after 3 seconds
        new Thread(() -> {
            try {
                Thread.sleep(3000);
                javafx.application.Platform.runLater(() -> showLeaderboard());
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }
    
    private void showLeaderboard() {
        if (gameTimer != null) gameTimer.stop();
        saveCurrentScore();
        LeaderboardScreen leaderboard = new LeaderboardScreen(stage, user, this);
        stage.setScene(leaderboard.createScene());
    }
    
    private void logout() {
        if (gameTimer != null) gameTimer.stop();
        saveCurrentScore();
        LoginScreen loginScreen = new LoginScreen(stage);
        stage.setScene(loginScreen.createScene());
    }
    
    private void saveCurrentScore() {
        if (score > 0) {
            userDAO.saveScore(user.getId(), score);
            userDAO.updateHighScore(user.getId(), score);
        }
    }
}