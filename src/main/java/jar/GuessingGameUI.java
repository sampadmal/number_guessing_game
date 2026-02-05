package com.sampad;

import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class GuessingGameUI extends JFrame {

    private int randomNumber;
    private int attempts;

    private JTextField guessField;
    private JLabel feedbackLabel;
    private JLabel attemptsLabel;
    private JTextArea historyArea;
    private JButton guessButton;
    private JButton resetButton;

    public GuessingGameUI() {
        setTitle("🎯 Number Guessing Game");
        setSize(450, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        randomNumber = generateNumber();
        attempts = 0;

        setLayout(new BorderLayout(10, 10));

        // ===== Title =====
        JLabel titleLabel = new JLabel("Guess the Number!", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(40, 40, 120));
        add(titleLabel, BorderLayout.NORTH);

        // ===== Center Panel =====
        JPanel centerPanel = new JPanel(new GridLayout(5, 1, 8, 8));

        JLabel instructionLabel = new JLabel("Enter a number between 1 and 100:", JLabel.CENTER);

        guessField = new JTextField();
        guessField.setHorizontalAlignment(JTextField.CENTER);
        guessField.setFont(new Font("Arial", Font.BOLD, 18));

        guessButton = new JButton("Guess 🎲");
        guessButton.setBackground(new Color(70, 130, 180));
        guessButton.setForeground(Color.WHITE);

        resetButton = new JButton("Reset 🔄");
        resetButton.setBackground(new Color(220, 20, 60));
        resetButton.setForeground(Color.WHITE);

        feedbackLabel = new JLabel("Make your first guess!", JLabel.CENTER);
        feedbackLabel.setFont(new Font("Arial", Font.BOLD, 14));

        centerPanel.add(instructionLabel);
        centerPanel.add(guessField);
        centerPanel.add(guessButton);
        centerPanel.add(resetButton);
        centerPanel.add(feedbackLabel);

        add(centerPanel, BorderLayout.CENTER);

        // ===== Bottom Panel =====
        JPanel bottomPanel = new JPanel(new BorderLayout());

        attemptsLabel = new JLabel("Attempts: 0");
        bottomPanel.add(attemptsLabel, BorderLayout.WEST);

        historyArea = new JTextArea(5, 20);
        historyArea.setEditable(false);
        historyArea.setBorder(BorderFactory.createTitledBorder("Guess History"));
        JScrollPane scrollPane = new JScrollPane(historyArea);

        bottomPanel.add(scrollPane, BorderLayout.CENTER);

        add(bottomPanel, BorderLayout.SOUTH);

        // ===== Actions =====
        guessButton.addActionListener(e -> checkGuess());
        resetButton.addActionListener(e -> resetGame());

        // Enter key support
        guessField.addActionListener(e -> checkGuess());
    }

    private int generateNumber() {
        return new Random().nextInt(100) + 1;
    }

    private void checkGuess() {
        try {
            int guess = Integer.parseInt(guessField.getText());
            attempts++;
            attemptsLabel.setText("Attempts: " + attempts);
            historyArea.append(guess + "\n");

            if (guess < randomNumber) {
                feedbackLabel.setText("⬆ Too low! Try again.");
            } else if (guess > randomNumber) {
                feedbackLabel.setText("⬇ Too high! Try again.");
            } else {
                feedbackLabel.setText("🎉 Correct! You won in " + attempts + " tries!");
                guessButton.setEnabled(false);
            }

            guessField.setText("");
            guessField.requestFocus();

        } catch (NumberFormatException e) {
            feedbackLabel.setText("⚠ Please enter a valid number.");
        }
    }

    private void resetGame() {
        randomNumber = generateNumber();
        attempts = 0;
        attemptsLabel.setText("Attempts: 0");
        feedbackLabel.setText("Game reset! Guess again.");
        historyArea.setText("");
        guessField.setText("");
        guessButton.setEnabled(true);
        guessField.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GuessingGameUI().setVisible(true));
    }
}

