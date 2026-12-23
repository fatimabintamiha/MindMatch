
package mindmatch;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class CardButton extends JButton {

    private String animal;
    private boolean matched;

    // Card colours
    private final Color PINK = new Color(245, 210, 225);
    private final Color DARK_PINK = new Color(210, 105, 150);
    private final Color GREEN = new Color(120, 190, 135);

    // Constructor
    public CardButton(String animal) {

        this.animal = animal;
        this.matched = false;

        // Hidden card appearance
        setText("?");

        setIcon(null);

        setFont(new Font("Arial", Font.BOLD, 38));

        setHorizontalAlignment(SwingConstants.CENTER);
        setVerticalAlignment(SwingConstants.CENTER);

        setBackground(PINK);
        setForeground(DARK_PINK);

        setFocusPainted(false);
        setOpaque(true);

        // Dark pink border for unmatched cards
        setBorder(
            BorderFactory.createLineBorder(
                DARK_PINK, 4
            )
        );
    }

    // Find the correct animal image
    private String getImagePath() {

        switch (animal) {

            case "🐱":
                return "animals/cat.png";

            case "🐼":
                return "animals/panda.png";

            case "🐰":
                return "animals/rabbit.png";

            case "🦊":
                return "animals/fox.png";

            case "🐻":
                return "animals/bear.png";

            case "🐸":
                return "animals/frog.png";

            case "🐵":
                return "animals/monkey.png";

            case "🐧":
                return "animals/penguin.png";

            default:
                return null;
        }
    }

    // Display the animal image
    public void reveal() {

        String imagePath = getImagePath();

        if (imagePath != null) {

            File imageFile = new File(imagePath);

            if (imageFile.exists()) {

                ImageIcon originalIcon =
                    new ImageIcon(imagePath);

                Image image = originalIcon.getImage();

                Image resizedImage = image.getScaledInstance(
                    100,
                    100,
                    Image.SCALE_SMOOTH
                );

                setIcon(new ImageIcon(resizedImage));

                setText("");

            } else {

                setIcon(null);
                setText(animal);

                System.out.println(
                    "Image not found: " +
                    imageFile.getAbsolutePath()
                );
            }
        }

        // Keep the pink background
        setBackground(PINK);
    }

    // Hide the animal image
    public void hideCard() {

        if (!matched) {

            setIcon(null);

            setText("?");

            setBackground(PINK);

            // Restore dark pink border
            setBorder(
                BorderFactory.createLineBorder(
                    DARK_PINK, 4
                )
            );
        }
    }

    // Get animal name
    public String getAnimal() {

        return animal;
    }

    // Check whether card is matched
    public boolean isMatched() {

        return matched;
    }

    // Set matching status
    public void setMatched(boolean matched) {

        this.matched = matched;

        if (matched) {

            // Green border for matched cards
            setBorder(
                BorderFactory.createLineBorder(
                    GREEN, 4
                )
            );

            setBackground(PINK);

        } else {

            // Dark pink border for unmatched cards
            setBorder(
                BorderFactory.createLineBorder(
                    DARK_PINK, 4
                )
            );

            setBackground(PINK);
        }
    }
}
