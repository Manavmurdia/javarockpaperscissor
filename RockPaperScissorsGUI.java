import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class RockPaperScissorsGUI extends JFrame {
    private final String[] moves = {"Rock", "Paper", "Scissors"};
    private final Random random = new Random();
    private final JLabel resultLabel;
    private final JLabel computerMoveLabel;

    public RockPaperScissorsGUI() {
        setTitle("Rock Paper Scissors Game");
        setSize(550, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(28, 28, 36));

        // Title
        JLabel title = new JLabel("Rock  Paper  Scissors", JLabel.CENTER);
        title.setFont(new Font("Verdana", Font.BOLD, 34));
        title.setForeground(new Color(255, 215, 0));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 15, 0));
        add(title, BorderLayout.NORTH);

        // Buttons panel
        JPanel buttonPanel = new JPanel(new GridLayout(1, 3, 30, 20));
        buttonPanel.setBackground(new Color(28, 28, 36));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        JButton rockBtn = createButton("rock.png", "Rock");
        JButton paperBtn = createButton("paper.png", "Paper");
        JButton scissorsBtn = createButton("scissors.png", "Scissors");

        buttonPanel.add(rockBtn);
        buttonPanel.add(paperBtn);
        buttonPanel.add(scissorsBtn);
        add(buttonPanel, BorderLayout.CENTER);

        // Info panel for computer choice, result and quit button
        JPanel infoPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        infoPanel.setBackground(new Color(28, 28, 36));
        infoPanel.setBorder(BorderFactory.createEmptyBorder(10, 30, 30, 30));

        computerMoveLabel = new JLabel("Computer chose: ", JLabel.CENTER);
        computerMoveLabel.setForeground(new Color(173, 216, 230));
        computerMoveLabel.setFont(new Font("Consolas", Font.PLAIN, 20));

        resultLabel = new JLabel("Result: ", JLabel.CENTER);
        resultLabel.setForeground(new Color(144, 238, 144));
        resultLabel.setFont(new Font("Consolas", Font.BOLD, 26));

        JButton quitBtn = new JButton("Exit Game");
        quitBtn.setBackground(new Color(255, 69, 58));
        quitBtn.setForeground(Color.WHITE);
        quitBtn.setFocusPainted(false);
        quitBtn.setFont(new Font("Arial", Font.BOLD, 18));
        quitBtn.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));
        quitBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        quitBtn.addActionListener(e -> System.exit(0));

        infoPanel.add(computerMoveLabel);
        infoPanel.add(resultLabel);
        infoPanel.add(quitBtn);

        add(infoPanel, BorderLayout.SOUTH);

        // Button action listeners
        rockBtn.addActionListener(e -> play("Rock"));
        paperBtn.addActionListener(e -> play("Paper"));
        scissorsBtn.addActionListener(e -> play("Scissors"));
    }

    private JButton createButton(String imagePath, String moveName) {
        ImageIcon icon = new ImageIcon(imagePath);
        Image scaledImg = icon.getImage().getScaledInstance(130, 130, Image.SCALE_SMOOTH);
        JButton btn = new JButton(new ImageIcon(scaledImg));

        btn.setToolTipText(moveName);
        btn.setBackground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btn.setBorder(BorderFactory.createLineBorder(new Color(52, 152, 219), 3));
                btn.setBackground(new Color(245, 245, 245));
                btn.setLocation(btn.getX() - 2, btn.getY() - 2);
                btn.setSize(btn.getWidth() + 4, btn.getHeight() + 4);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btn.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
                btn.setBackground(Color.WHITE);
                btn.setLocation(btn.getX() + 2, btn.getY() + 2);
                btn.setSize(btn.getWidth() - 4, btn.getHeight() - 4);
            }

            @Override
            public void mousePressed(MouseEvent e) {
                btn.setBackground(new Color(200, 230, 255));
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                btn.setBackground(Color.WHITE);
            }
        });

        return btn;
    }

    private void play(String userMove) {
        String computerMove = moves[random.nextInt(3)];
        String result;
        String gifPath;

        if (userMove.equals(computerMove)) {
            result = "It's a Tie!";
            gifPath = "tie.gif";
        } else if (
            (userMove.equals("Rock") && computerMove.equals("Scissors")) ||
            (userMove.equals("Paper") && computerMove.equals("Rock")) ||
            (userMove.equals("Scissors") && computerMove.equals("Paper"))
        ) {
            result = "You Win!";
            gifPath = "win.gif";
        } else {
            result = "You Lose!";
            gifPath = "lose.gif";
        }

        resultLabel.setText("Result: " + result);
        computerMoveLabel.setText("Computer chose: " + computerMove);
        showGifPopup(result, gifPath);
    }

    private void showGifPopup(String title, String gifFile) {
        JFrame popup = new JFrame(title);
        popup.setSize(600, 450);
        popup.setLocationRelativeTo(this);
        popup.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        popup.setLayout(new BorderLayout());

        JLabel gifLabel = new JLabel(new ImageIcon(gifFile));
        gifLabel.setHorizontalAlignment(SwingConstants.CENTER);
        gifLabel.setVerticalAlignment(SwingConstants.CENTER);

        JButton closeBtn = new JButton("Close");
        closeBtn.setFont(new Font("Arial", Font.PLAIN, 18));
        closeBtn.setBackground(new Color(40, 167, 69));
        closeBtn.setForeground(Color.WHITE);
        closeBtn.setFocusPainted(false);
        closeBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        closeBtn.addActionListener(e -> popup.dispose());

        popup.add(gifLabel, BorderLayout.CENTER);
        popup.add(closeBtn, BorderLayout.SOUTH);
        popup.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            RockPaperScissorsGUI game = new RockPaperScissorsGUI();
            game.setLocationRelativeTo(null);
            game.setVisible(true);
        });
    }
}
