package com.mathstorm.model;

import java.util.Random;

public class MathProblem {
    private int num1;
    private int num2;
    private String operator;
    private int answer;
    private double yPosition;
    private boolean isLightning;
    private int difficulty;
    
    private static final Random random = new Random();
    private static final String[] operators = {"+", "-", "*"};
    
    public MathProblem(boolean isLightning, int difficulty) {
        this.isLightning = isLightning;
        this.difficulty = Math.max(1, Math.min(difficulty, 5)); // Clamp between 1-5
        generateProblem();
        this.yPosition = 0;
    }
    
    // Backward compatibility
    public MathProblem(boolean isLightning) {
        this(isLightning, 1);
    }
    
    private void generateProblem() {
        operator = operators[random.nextInt(operators.length)];
        
        switch (operator) {
            case "+":
                if (difficulty == 1) {
                    // Very Easy: 1-5 + 1-5
                    num1 = random.nextInt(5) + 1;
                    num2 = random.nextInt(5) + 1;
                } else if (difficulty <= 3) {
                    // Easy: 1-10 + 1-10
                    num1 = random.nextInt(10) + 1;
                    num2 = random.nextInt(10) + 1;
                } else if (difficulty == 4) {
                    // Medium: 1-50 + 1-50
                    num1 = random.nextInt(50) + 1;
                    num2 = random.nextInt(50) + 1;
                } else {
                    // Hard: 1-100 + 1-100
                    num1 = random.nextInt(100) + 1;
                    num2 = random.nextInt(100) + 1;
                }
                answer = num1 + num2;
                break;
            case "-":
                if (difficulty == 1) {
                    // Very Easy: 5-10 - 1-4
                    num1 = random.nextInt(6) + 5;
                    num2 = random.nextInt(4) + 1;
                } else if (difficulty <= 3) {
                    // Easy: 10-20 - 1-9
                    num1 = random.nextInt(11) + 10;
                    num2 = random.nextInt(9) + 1;
                } else if (difficulty == 4) {
                    // Medium: 25-75 - 1-25
                    num1 = random.nextInt(51) + 25;
                    num2 = random.nextInt(25) + 1;
                } else {
                    // Hard: 50-150 - 1-50
                    num1 = random.nextInt(101) + 50;
                    num2 = random.nextInt(50) + 1;
                }
                answer = num1 - num2;
                break;
            case "*":
                if (difficulty == 1) {
                    // Very Easy: 1-3 × 1-3
                    num1 = random.nextInt(3) + 1;
                    num2 = random.nextInt(3) + 1;
                } else if (difficulty <= 3) {
                    // Easy: 1-5 × 1-5
                    num1 = random.nextInt(5) + 1;
                    num2 = random.nextInt(5) + 1;
                } else if (difficulty == 4) {
                    // Medium: 1-12 × 1-12
                    num1 = random.nextInt(12) + 1;
                    num2 = random.nextInt(12) + 1;
                } else {
                    // Hard: 1-20 × 1-15
                    num1 = random.nextInt(20) + 1;
                    num2 = random.nextInt(15) + 1;
                }
                answer = num1 * num2;
                break;
        }
    }
    
    public String getProblemText() {
        return num1 + " " + operator + " " + num2 + " = ?";
    }
    
    public int getAnswer() { return answer; }
    public double getYPosition() { return yPosition; }
    public void setYPosition(double yPosition) { this.yPosition = yPosition; }
    public boolean isLightning() { return isLightning; }
    public int getDifficulty() { return difficulty; }
}