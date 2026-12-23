
package mindmatch;

import javax.swing.*;
import java.awt.*;

public class GameFrame extends JFrame {

    private CardButton[] cards = new CardButton[16];

    private CardButton firstCard = null;
    private CardButton secondCard = null;

    private JLabel movesLabel;
    private JLabel matchesLabel;
    private JLabel timerLabel;

    private int moves = 0;
    private int matches = 0;
    private int seconds = 0;

    private boolean locked = false;

    private String playerName;

    private Timer gameTimer;
    private Timer mismatchTimer;

    public GameFrame(String playerName) {

        this.playerName = playerName;

        setTitle("MindMatch - Animal Memory Game");
        setSize(650, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Main background
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBackground(new Color(255, 235, 245));

        // Header panel
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new GridLayout(3, 1));
        headerPanel.setBackground(new Color(255, 235, 245));

        // Game title
        JLabel title = new JLabel(
            "MindMatch", SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 34));
        title.setForeground(new Color(190, 90, 140));

        // Player name
        JLabel playerLabel = new JLabel(
            "Player: " + playerName,
            SwingConstants.CENTER
        );

        playerLabel.setFont(new Font("Arial", Font.BOLD, 16));

        // Instructions
        JLabel instruction = new JLabel(
            "Find all 8 matching animal pairs!",
            SwingConstants.CENTER
        );

        instruction.setFont(new Font("Arial", Font.PLAIN, 14));

        headerPanel.add(title);
        headerPanel.add(playerLabel);
        headerPanel.add(instruction);

        // Statistics panel
        JPanel statsPanel = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 25, 10)
        );

        statsPanel.setBackground(new Color(255, 235, 245));

        movesLabel = new JLabel("Moves: 0");
        matchesLabel = new JLabel("Matches: 0/8");
        timerLabel = new JLabel("Time: 0 sec");

        movesLabel.setFont(new Font("Arial", Font.BOLD, 15));
        matchesLabel.setFont(new Font("Arial", Font.BOLD, 15));
        timerLabel.setFont(new Font("Arial", Font.BOLD, 15));

        statsPanel.add(movesLabel);
        statsPanel.add(matchesLabel);
        statsPanel.add(timerLabel);

        // Top section
        JPanel topPanel = new JPanel(new BorderLayout());

        topPanel.setBackground(new Color(255, 235, 245));

        topPanel.add(headerPanel, BorderLayout.NORTH);
        topPanel.add(statsPanel, BorderLayout.SOUTH);

        // Card panel
        JPanel cardPanel = new JPanel();

        cardPanel.setLayout(
            new GridLayout(4, 4, 12, 12)
        );

        cardPanel.setBackground(new Color(255, 235, 245));

        cardPanel.setBorder(
            BorderFactory.createEmptyBorder(15, 20, 15, 20)
        );

        // Create cards
        GameLogic logic = new GameLogic();

        for (int i = 0; i < 16; i++) {

            cards[i] = new CardButton(
                logic.getAnimal(i)
            );

            final int index = i;

            cards[i].addActionListener(e -> {
                cardClicked(cards[index]);
            });

            cardPanel.add(cards[i]);
        }

        // Restart button
        JButton restartButton = createButton(
            "Restart Game",
            new Color(230, 160, 190)
        );

        restartButton.addActionListener(e -> {

            int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to restart the game?",
                "Restart Game",
                JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {

                stopTimers();

                dispose();

                new GameFrame(playerName);
            }
        });

        // Skip button
        JButton skipButton = createButton(
            "Skip Game",
            new Color(210, 105, 150)
        );

        skipButton.addActionListener(e -> {

            int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to skip this game?",
                "Skip Game",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
            );

            if (choice == JOptionPane.YES_OPTION) {

                // Stop all timers
                stopTimers();

                // Close current game
                dispose();

                // Return to welcome screen
                new WelcomeFrame();
            }
        });

        // Bottom panel
        JPanel bottomPanel = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 20, 15)
        );

        bottomPanel.setBackground(new Color(255, 235, 245));

        bottomPanel.add(restartButton);
        bottomPanel.add(skipButton);

        // Add everything to main panel
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(cardPanel, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // Game timer
        gameTimer = new Timer(1000, e -> {

            seconds++;

            timerLabel.setText("Time: " + seconds + " sec");

        });

        gameTimer.start();

        setVisible(true);
    }

    // Create styled buttons
    private JButton createButton(String text, Color color) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 15));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    // Stop all game timers
    private void stopTimers() {

        if (gameTimer != null) {
            gameTimer.stop();
        }

        if (mismatchTimer != null) {
            mismatchTimer.stop();
        }
    }

    // Handle card clicks
    private void cardClicked(CardButton card) {

        if (locked || card.isMatched()) {
            return;
        }

        if (card == firstCard) {
            return;
        }

        card.reveal();

        if (firstCard == null) {

            firstCard = card;

        } else {

            secondCard = card;

            moves++;

            movesLabel.setText("Moves: " + moves);

            checkMatch();
        }
    }

    // Check matching cards
    private void checkMatch() {

        if (firstCard.getAnimal().equals(
            secondCard.getAnimal())) {

            firstCard.setMatched(true);
            secondCard.setMatched(true);

            matches++;

            matchesLabel.setText(
                "Matches: " + matches + "/8"
            );

            firstCard = null;
            secondCard = null;

            if (matches == 8) {

                finishGame();
            }

        } else {

            locked = true;

            mismatchTimer = new Timer(800, e -> {

                firstCard.hideCard();
                secondCard.hideCard();

                firstCard = null;
                secondCard = null;

                locked = false;

                mismatchTimer = null;

            });

            mismatchTimer.setRepeats(false);

            mismatchTimer.start();
        }
    }

    // Winning screen
    private void finishGame() {

        stopTimers();

        ScoreManager.saveScore(
            playerName, moves, seconds
        );

        int choice = JOptionPane.showConfirmDialog(
            this,

            "Congratulations, " + playerName +
            "!\nYou matched all animals!" +
            "\nMoves: " + moves +
            "\nTime: " + seconds + " seconds" +
            "\n\nPlay again?",

            "You Won!",

            JOptionPane.YES_NO_OPTION
        );

        dispose();

        if (choice == JOptionPane.YES_OPTION) {

            new WelcomeFrame();
        }
    }
}
