# Math Storm Game

A fast-paced math game where problems fall from the top and players must solve them before they hit the ground.

## Features

- **Login System**: User registration and authentication
- **Game Mechanics**: 
  - Math problems fall from top to bottom
  - Combo multiplier for consecutive correct answers
  - Lightning problems generated on wrong answers
  - Score tracking and high scores
- **Leaderboard**: Top 10 players with highest scores
- **Database Storage**: MySQL database for users and scores

## Setup Instructions

### Prerequisites
- Java 11 or higher
- Maven 3.6+
- MySQL Server
- JavaFX SDK

### Database Setup
1. Install MySQL Server
2. Create a database named `mathstorm`
3. Update database credentials in `DatabaseConnection.java` if needed:
   - URL: `jdbc:mysql://localhost:3306/mathstorm`
   - Username: `root`
   - Password: `` (empty by default)

### Running the Application
1. Navigate to the project directory
2. Run: `mvn clean compile`
3. Run: `mvn javafx:run`

### Alternative Run Method
```bash
java --module-path /path/to/javafx/lib --add-modules javafx.controls,javafx.fxml -cp target/classes com.mathstorm.MathStormApp
```

## Game Rules

1. **Login/Register**: Create an account or login with existing credentials
2. **Gameplay**: 
   - Math problems fall slowly from top to bottom
   - Type the answer for the lowest falling problem and press Enter
   - Correct answers increase your combo multiplier (max 10x) and speed
   - Wrong answers reset combo and add 2 lightning problems
   - **GAME OVER**: If any problem reaches the bottom!
3. **Scoring**: Base score is 10 points × combo multiplier
4. **Speed**: Game speed increases with each correct answer (max 3x)
5. **Leaderboard**: View top scores and compete with other players

## Project Structure

```
MathStorm/
├── src/main/java/com/mathstorm/
│   ├── MathStormApp.java          # Main application class
│   ├── model/
│   │   ├── User.java              # User data model
│   │   └── MathProblem.java       # Math problem generator
│   ├── database/
│   │   ├── DatabaseConnection.java # Database connection
│   │   └── UserDAO.java           # Database operations
│   └── ui/
│       ├── LoginScreen.java       # Login/Register UI
│       ├── GameScreen.java        # Main game UI
│       └── LeaderboardScreen.java # Leaderboard UI
├── pom.xml                        # Maven configuration
└── README.md                      # This file
```

## Technologies Used

- **Backend**: Java 11
- **Frontend**: JavaFX
- **Database**: MySQL
- **Build Tool**: Maven
- **JDBC**: MySQL Connector/J