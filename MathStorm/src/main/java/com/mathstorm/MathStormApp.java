package com.mathstorm;

import com.mathstorm.database.DatabaseConnection;
import com.mathstorm.ui.LoginScreen;
import javafx.application.Application;
import javafx.stage.Stage;

public class MathStormApp extends Application {
    
    @Override
    public void start(Stage primaryStage) {
        // Initialize database
        DatabaseConnection.initializeDatabase();
        
        primaryStage.setTitle("Math Storm");
        primaryStage.setResizable(false);
        
        LoginScreen loginScreen = new LoginScreen(primaryStage);
        primaryStage.setScene(loginScreen.createScene());
        primaryStage.show();
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}