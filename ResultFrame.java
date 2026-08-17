import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ResultFrame extends JFrame {
    private String username;
    private int score;
    private int totalQuestions;

    private JLabel titleLabel;
    private JLabel userLabel;
    private JLabel scoreLabel;
    private JLabel totalLabel;
    private JLabel percentageLabel;
    private JLabel gradeLabel;
    private JButton restartButton;
    private JButton exitButton;

    public ResultFrame(String username, int score, int totalQuestions) {
        this.username = username;
        this.score = score;
        this.totalQuestions = totalQuestions;

        buildUI();
    }

    private void buildUI() {
        setTitle("Quiz Results");
        setSize(440, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(new Color(245, 247, 250));
        mainPanel.setLayout(null);
        setContentPane(mainPanel);

        JPanel headerPanel = new JPanel(null);
        headerPanel.setBounds(0, 0, 440, 60);
        headerPanel.setBackground(new Color(30, 80, 160));
        mainPanel.add(headerPanel);

        titleLabel = new JLabel("Quiz Completed!", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBounds(0, 14, 440, 32);
        headerPanel.add(titleLabel);

        JPanel resultCard = new JPanel(null);
        resultCard.setBounds(30, 80, 380, 240);
        resultCard.setBackground(Color.WHITE);
        resultCard.setBorder(BorderFactory.createLineBorder(new Color(210, 218, 232), 1));
        mainPanel.add(resultCard);

        userLabel = new JLabel("Player: " + username, SwingConstants.CENTER);
        userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        userLabel.setForeground(new Color(80, 90, 110));
        userLabel.setBounds(0, 16, 380, 24);
        resultCard.add(userLabel);

        JSeparator sep = new JSeparator();
        sep.setBounds(30, 46, 320, 2);
        sep.setForeground(new Color(225, 230, 240));
        resultCard.add(sep);

        double percentage = ((double) score / totalQuestions) * 100;
        String grade = getGrade(percentage);
        Color gradeColor = getGradeColor(percentage);

        scoreLabel = new JLabel("Score: " + score + " / " + totalQuestions, SwingConstants.CENTER);
        scoreLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        scoreLabel.setForeground(new Color(30, 80, 160));
        scoreLabel.setBounds(0, 58, 380, 36);
        resultCard.add(scoreLabel);

        totalLabel = new JLabel("Total Questions: " + totalQuestions, SwingConstants.CENTER);
        totalLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        totalLabel.setForeground(new Color(60, 70, 90));
        totalLabel.setBounds(0, 104, 380, 24);
        resultCard.add(totalLabel);

        percentageLabel = new JLabel(String.format("Percentage: %.1f%%", percentage), SwingConstants.CENTER);
        percentageLabel.setFont(new Font("Segoe UI", Font.BOLD, 15));
        percentageLabel.setForeground(new Color(60, 70, 90));
        percentageLabel.setBounds(0, 136, 380, 24);
        resultCard.add(percentageLabel);

        gradeLabel = new JLabel("Grade: " + grade, SwingConstants.CENTER);
        gradeLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        gradeLabel.setForeground(gradeColor);
        gradeLabel.setBounds(0, 170, 380, 28);
        resultCard.add(gradeLabel);

        restartButton = new JButton("Restart Quiz");
        restartButton.setBounds(30, 342, 175, 38);
        restartButton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        restartButton.setBackground(new Color(30, 80, 160));
        restartButton.setForeground(Color.WHITE);
        restartButton.setFocusPainted(false);
        restartButton.setBorderPainted(false);
        restartButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        mainPanel.add(restartButton);

        exitButton = new JButton("Exit");
        exitButton.setBounds(225, 342, 175, 38);
        exitButton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        exitButton.setBackground(new Color(180, 60, 60));
        exitButton.setForeground(Color.WHITE);
        exitButton.setFocusPainted(false);
        exitButton.setBorderPainted(false);
        exitButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        mainPanel.add(exitButton);

        restartButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
                new LoginFrame();
            }
        });

        exitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        setVisible(true);
    }

    private String getGrade(double percentage) {
        if (percentage >= 90) return "A+  Excellent!";
        if (percentage >= 75) return "A  Very Good";
        if (percentage >= 60) return "B  Good";
        if (percentage >= 40) return "C  Average";
        return "D  Needs Improvement";
    }

    private Color getGradeColor(double percentage) {
        if (percentage >= 75) return new Color(30, 140, 60);
        if (percentage >= 50) return new Color(180, 120, 0);
        return new Color(180, 50, 50);
    }
}
