
package mindmatch;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ScoreManager {

    private static final Path SCORE_FILE =
        Path.of("scores", "highscore.txt");

    // Save player score
    public static void saveScore(
        String playerName, int moves, int seconds) {

        try {

            Files.createDirectories(SCORE_FILE.getParent());

            // Avoid breaking the file format
            playerName = playerName.replace("|", " ")
                                   .replace("\n", " ");

            String record =
                playerName + "|" + moves + "|" + seconds
                + System.lineSeparator();

            Files.writeString(
                SCORE_FILE,
                record,
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND
            );

            System.out.println("Score saved successfully!");

        } catch (IOException e) {

            System.out.println("Could not save score.");
            e.printStackTrace();
        }
    }

    // Read and display high scores
    public static String getHighScores() {

        List<Score> scoreList = new ArrayList<>();

        try {

            Files.createDirectories(SCORE_FILE.getParent());

            if (!Files.exists(SCORE_FILE)) {
                return "No scores saved yet!\nPlay a game first.";
            }

            List<String> lines =
                Files.readAllLines(SCORE_FILE);

            for (String line : lines) {

                try {

                    String[] data = line.split("\\|");

                    if (data.length != 3) {
                        continue;
                    }

                    String name = data[0].trim();

                    // Support the old file format
                    if (name.startsWith("Player:")) {
                        name = name.substring(7).trim();
                    }

                    // Extract numbers from old or new formats
                    String moveText =
                        data[1].replaceAll("[^0-9]", "");

                    String timeText =
                        data[2].replaceAll("[^0-9]", "");

                    if (name.isEmpty() ||
                        moveText.isEmpty() ||
                        timeText.isEmpty()) {
                        continue;
                    }

                    int moves = Integer.parseInt(moveText);
                    int seconds = Integer.parseInt(timeText);

                    scoreList.add(
                        new Score(name, moves, seconds)
                    );

                } catch (NumberFormatException e) {

                    // Ignore an invalid individual record
                    System.out.println(
                        "Skipping invalid score: " + line
                    );
                }
            }

            if (scoreList.isEmpty()) {
                return "No valid scores found yet!\nComplete a game to save your score.";
            }

            // Lowest moves first, then shortest time
            scoreList.sort(
                Comparator.comparingInt((Score s) -> s.moves)
                    .thenComparingInt(s -> s.seconds)
            );

            // Display top 10 players
            StringBuilder result = new StringBuilder();

            result.append("          HIGH SCORES\n\n");

            int limit = Math.min(10, scoreList.size());

            for (int i = 0; i < limit; i++) {

                Score s = scoreList.get(i);

                result.append(i + 1)
                    .append(". ")
                    .append(s.name)
                    .append(" - ")
                    .append(s.moves)
                    .append(" moves - ")
                    .append(s.seconds)
                    .append(" seconds\n");
            }

            return result.toString();

        } catch (IOException e) {

            e.printStackTrace();

            return "Unable to read high scores.\nCheck file permissions.";
        }
    }

    // Store one player's score
    private static class Score {

        String name;
        int moves;
        int seconds;

        Score(String name, int moves, int seconds) {

            this.name = name;
            this.moves = moves;
            this.seconds = seconds;
        }
    }
}
