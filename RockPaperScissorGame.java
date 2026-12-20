package student;

import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class RockPaperScissorGame extends JFrame {


    int userScore = 0;
    int computerScore = 0;

    Random random = new Random();

    JLabel resultLabel;
    JLabel userScoreLabel;
    JLabel computerScoreLabel;

    Color background = new Color(20, 20, 35);
    Color purple = new Color(145, 80, 255);
    Color blue = new Color(50, 150, 255);
    
    private static final long serialVersionUID = 1L;
    
    RockPaperScissorGame() {

        setTitle("Rock Paper Scissors");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(background);
        mainPanel.setLayout(new BorderLayout(15, 20));
        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(25, 25, 25, 25));

        // TITLE
        JLabel title = new JLabel(
            "ROCK  PAPER  SCISSORS", JLabel.CENTER);

        title.setFont(new Font("Arial", Font.BOLD, 27));
        title.setForeground(Color.WHITE);

        mainPanel.add(title, BorderLayout.NORTH);

        // SCORE PANEL
        JPanel scorePanel = new JPanel();
        scorePanel.setBackground(background);

        userScoreLabel = new JLabel("YOU: 0");
        computerScoreLabel = new JLabel("COMPUTER: 0");

        userScoreLabel.setForeground(blue);
        computerScoreLabel.setForeground(purple);

        userScoreLabel.setFont(
            new Font("Arial", Font.BOLD, 20));

        computerScoreLabel.setFont(
            new Font("Arial", Font.BOLD, 20));

        scorePanel.add(userScoreLabel);
        scorePanel.add(Box.createHorizontalStrut(40));
        scorePanel.add(computerScoreLabel);

        // GAME BUTTONS
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(background);

        JButton rock = createButton("🪨 ROCK", blue);
        JButton paper = createButton("📄 PAPER", purple);
        JButton scissors = createButton("✂ SCISSORS",
                                         new Color(255, 100, 120));

        buttonPanel.add(rock);
        buttonPanel.add(paper);
        buttonPanel.add(scissors);

        // RESULT
        resultLabel = new JLabel(
            "Choose Your Move!", JLabel.CENTER);

        resultLabel.setFont(
            new Font("Arial", Font.BOLD, 21));

        resultLabel.setForeground(Color.WHITE);

        // RESTART BUTTON
        JButton restart = createButton(
            "RESTART", new Color(60, 190, 130));

        restart.addActionListener(e -> resetGame());

        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(background);
        bottomPanel.setLayout(new GridLayout(2, 1, 10, 10));

        bottomPanel.add(resultLabel);
        bottomPanel.add(restart);

        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(background);
        centerPanel.setLayout(new BorderLayout(15, 25));

        centerPanel.add(scorePanel, BorderLayout.NORTH);
        centerPanel.add(buttonPanel, BorderLayout.CENTER);
        centerPanel.add(bottomPanel, BorderLayout.SOUTH);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        add(mainPanel);

        // BUTTON ACTIONS
        rock.addActionListener(e -> play("Rock"));
        paper.addActionListener(e -> play("Paper"));
        scissors.addActionListener(e -> play("Scissors"));

        setVisible(true);
    }

    JButton createButton(String text, Color color) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 17));
        button.setForeground(Color.WHITE);
        button.setBackground(color);

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);

        button.setPreferredSize(new Dimension(145, 65));

        return button;
    }

    void play(String user) {

        String[] choices = {
            "Rock", "Paper", "Scissors"
        };

        String computer = choices[random.nextInt(3)];

        String result;

        if (user.equals(computer)) {

            result = "IT'S A DRAW!";
            resultLabel.setForeground(Color.YELLOW);

        } else if (

            (user.equals("Rock") &&
             computer.equals("Scissors")) ||

            (user.equals("Paper") &&
             computer.equals("Rock")) ||

            (user.equals("Scissors") &&
             computer.equals("Paper"))

        ) {

            result = "YOU WIN!";
            userScore++;
            resultLabel.setForeground(
                new Color(60, 220, 140));

        } else {

            result = "COMPUTER WINS!";
            computerScore++;
            resultLabel.setForeground(
                new Color(255, 100, 120));
        }

        resultLabel.setText(
            "You: " + user +
            " | Computer: " + computer +
            " | " + result
        );

        userScoreLabel.setText("YOU: " + userScore);

        computerScoreLabel.setText(
            "COMPUTER: " + computerScore);
    }

    void resetGame() {

        userScore = 0;
        computerScore = 0;

        userScoreLabel.setText("YOU: 0");
        computerScoreLabel.setText("COMPUTER: 0");

        resultLabel.setText("Choose Your Move!");
        resultLabel.setForeground(Color.WHITE);
    }

    public static void main(String[] args) {

        new RockPaperScissorGame();

    }
}



