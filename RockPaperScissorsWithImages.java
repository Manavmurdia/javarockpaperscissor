import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class RockPaperScissorsWithImages {
    JFrame frame;
    JLabel titleLabel, resultLabel, computerMoveLabel;
    JButton rockBtn, paperBtn, scissorsBtn;
    String[] moves = {"Rock", "Paper", "Scissors"};
    Random random = new Random();

    public RockPaperScissorsWithImages() {
        frame = new JFrame("Rock Paper Scissors Game");
        frame.setSize(400, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Title Label
        titleLabel = new JLabel("Rock Paper Scissors", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        frame.add(titleLabel, BorderLayout.NORTH);

        // Panel for Buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout());

        // Load and resize icons
        rockBtn = new JButton(resizeIcon("rock.png", 80, 80));
        paperBtn = new JButton(resizeIcon("paper.png", 80, 80));
        scissorsBtn = new JButton(resizeIcon("scissors.png", 80, 80));

        // Add buttons to panel
        buttonPanel.add(rockBtn);
        buttonPanel.add(paperBtn);
        buttonPanel.add(scissorsBtn);

        frame.add(buttonPanel, BorderLayout.CENTER);

        // Result and computer move label
        resultLabel = new JLabel("Choose your move", JLabel.CENTER);
        resultLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        resultLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 5, 0));
        frame.add(resultLabel, BorderLayout.SOUTH);

        computerMoveLabel = new JLabel("", JLabel.CENTER);
        computerMoveLabel.setFont(new Font("Arial", Font.ITALIC, 16));
        frame.add(computerMoveLabel, BorderLayout.AFTER_LAST_LINE);

        // Button actions
        rockBtn.addActionListener(e -> playGame("Rock"));
        paperBtn.addActionListener(e -> playGame("Paper"));
        scissorsBtn.addActionListener(e -> playGame("Scissors"));

        frame.setVisible(true);
    }

    private void playGame(String userMove) {
        String compMove = moves[random.nextInt(3)];
        String result;

        if (userMove.equals(compMove)) {
            result = "It's a Tie!";
        } else if (
            (userMove.equals("Rock") && compMove.equals("Scissors")) ||
            (userMove.equals("Paper") && compMove.equals("Rock")) ||
            (userMove.equals("Scissors") && compMove.equals("Paper"))
        ) {
            result = "You Win!";
        } else {
            result = "You Lose!";
        }

        resultLabel.setText("Result: " + result);
        computerMoveLabel.setText("Computer chose: " + compMove);
    }

    private ImageIcon resizeIcon(String fileName, int width, int height) {
        ImageIcon icon = new ImageIcon(fileName);
        Image img = icon.getImage();
        Image resized = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(resized);
    }

    public static void main(String[] args) {
        new RockPaperScissorsWithImages();
    }
}
