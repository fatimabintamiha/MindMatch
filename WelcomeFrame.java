
package mindmatch;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class WelcomeFrame extends JFrame {

    private JTextField nameField;

    // Pastel colours
    private final Color PINK = new Color(255, 235, 245);
    private final Color DARK_PINK = new Color(190, 90, 140);
    private final Color LIGHT_PINK = new Color(255, 220, 235);
    private final Color LAVENDER = new Color(230, 220, 250);
    private final Color TEXT = new Color(100, 70, 90);

    public WelcomeFrame() {

        setTitle("MindMatch - Animal Memory Game");
        setSize(600, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Main background
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(PINK);
        mainPanel.setBorder(
            new EmptyBorder(25, 35, 20, 35)
        );

        // Main content panel
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(
            new BoxLayout(contentPanel, BoxLayout.Y_AXIS)
        );

        contentPanel.setBackground(PINK);

        // Small top message
        JLabel topMessage = new JLabel(
            "A LITTLE GAME OF MEMORY AND FUN"
        );

        topMessage.setFont(
            new Font("Segoe UI", Font.BOLD, 12)
        );

        topMessage.setForeground(DARK_PINK);
        topMessage.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Game title
        JLabel title = new JLabel("MindMatch");

        title.setFont(
            new Font("Segoe UI", Font.BOLD, 55)
        );

        title.setForeground(DARK_PINK);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Subtitle
        JLabel subtitle = new JLabel(
            "Match the Animals, Train Your Brain!"
        );

        subtitle.setFont(
            new Font("Segoe UI", Font.PLAIN, 17)
        );

        subtitle.setForeground(TEXT);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Decorative divider
        JLabel decoration = new JLabel(
            "~~~~~~~~~~~~~~~~~~~~~~~~"
        );

        decoration.setFont(
            new Font("Segoe UI", Font.BOLD, 18)
        );

        decoration.setForeground(new Color(220, 150, 185));
        decoration.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Welcome message
        JLabel welcome = new JLabel(
            "Welcome!"
        );

        welcome.setFont(
            new Font("Segoe UI", Font.BOLD, 21)
        );

        welcome.setForeground(TEXT);
        welcome.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Instructions
        JLabel instruction = new JLabel(
            "Enter your name to start playing."
        );

        instruction.setFont(
            new Font("Segoe UI", Font.PLAIN, 14)
        );

        instruction.setForeground(TEXT);
        instruction.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Name label
        JLabel nameLabel = new JLabel("YOUR NAME");

        nameLabel.setFont(
            new Font("Segoe UI", Font.BOLD, 13)
        );

        nameLabel.setForeground(DARK_PINK);
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Name input
        nameField = new JTextField();

        nameField.setFont(
            new Font("Segoe UI", Font.PLAIN, 17)
        );

        nameField.setHorizontalAlignment(
            JTextField.CENTER
        );

        nameField.setMaximumSize(
            new Dimension(430, 45)
        );

        nameField.setBackground(Color.WHITE);

        nameField.setBorder(
            BorderFactory.createCompoundBorder(
                new LineBorder(LIGHT_PINK, 2, true),
                new EmptyBorder(5, 10, 5, 10)
            )
        );

        // Start Game button
        JButton startButton = createButton(
            "START GAME",
            DARK_PINK,
            Color.WHITE
        );

        // High Scores button
        JButton scoreButton = createButton(
            "HIGH SCORES",
            LAVENDER,
            TEXT
        );

        // Start button action
        startButton.addActionListener(e -> {

            String playerName =
                nameField.getText().trim();

            if (playerName.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please enter your name first!",
                    "Oops!",
                    JOptionPane.INFORMATION_MESSAGE
                );

            } else {

                new GameFrame(playerName);
                dispose();
            }
        });

        // Enter key also starts game
        nameField.addActionListener(e ->
            startButton.doClick()
        );

        // High scores action
        scoreButton.addActionListener(e -> {

            String scores = ScoreManager.getHighScores();

            JTextArea scoreArea = new JTextArea(scores);

            scoreArea.setFont(
                new Font("Segoe UI", Font.PLAIN, 16)
            );

            scoreArea.setEditable(false);
            scoreArea.setBackground(
                new Color(255, 245, 250)
            );

            scoreArea.setForeground(TEXT);

            scoreArea.setMargin(
                new Insets(15, 15, 15, 15)
            );

            JScrollPane scrollPane =
                new JScrollPane(scoreArea);

            scrollPane.setPreferredSize(
                new Dimension(380, 280)
            );

            JOptionPane.showMessageDialog(
                this,
                scrollPane,
                "MindMatch - High Scores",
                JOptionPane.INFORMATION_MESSAGE
            );
        });

        // Footer
        JLabel footer = new JLabel(
            "Take your time. Find every matching pair!"
        );

        footer.setFont(
            new Font("Segoe UI", Font.ITALIC, 12)
        );

        footer.setForeground(
            new Color(170, 120, 150)
        );

        footer.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Add components
        contentPanel.add(topMessage);
        contentPanel.add(Box.createVerticalStrut(12));

        contentPanel.add(title);
        contentPanel.add(Box.createVerticalStrut(5));

        contentPanel.add(subtitle);
        contentPanel.add(Box.createVerticalStrut(12));

        contentPanel.add(decoration);
        contentPanel.add(Box.createVerticalStrut(18));

        contentPanel.add(welcome);
        contentPanel.add(Box.createVerticalStrut(8));

        contentPanel.add(instruction);
        contentPanel.add(Box.createVerticalStrut(25));

        contentPanel.add(nameLabel);
        contentPanel.add(Box.createVerticalStrut(8));

        contentPanel.add(nameField);
        contentPanel.add(Box.createVerticalStrut(25));

        contentPanel.add(startButton);
        contentPanel.add(Box.createVerticalStrut(12));

        contentPanel.add(scoreButton);
        contentPanel.add(Box.createVerticalStrut(25));

        contentPanel.add(footer);

        // Add content to window
        mainPanel.add(
            contentPanel,
            BorderLayout.CENTER
        );

        add(mainPanel);

        setVisible(true);
    }

    // Create styled buttons
    private JButton createButton(
        String text,
        Color background,
        Color foreground
    ) {

        JButton button = new JButton(text);

        button.setFont(
            new Font("Segoe UI", Font.BOLD, 16)
        );

        button.setForeground(foreground);
        button.setBackground(background);

        button.setMaximumSize(
            new Dimension(260, 48)
        );

        button.setPreferredSize(
            new Dimension(260, 48)
        );

        button.setAlignmentX(Component.CENTER_ALIGNMENT);

        button.setFocusPainted(false);
        button.setOpaque(true);

        button.setBorder(
            new CompoundBorder(
                new LineBorder(Color.WHITE, 2, true),
                new EmptyBorder(8, 20, 8, 20)
            )
        );

        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        return button;
    }
}
