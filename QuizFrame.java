import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class QuizFrame extends JFrame {
    private Question[] questions;
    private int currentIndex;
    private int score;
    private int timeLeft;
    private javax.swing.Timer countdownTimer;
    private String username;

    private JLabel questionNumberLabel;
    private JLabel timerLabel;
    private JLabel questionTextLabel;
    private JRadioButton[] optionButtons;
    private ButtonGroup buttonGroup;
    private JButton nextButton;
    private JPanel optionsPanel;

    public QuizFrame(String username) {
        this.username = username;
        this.currentIndex = 0;
        this.score = 0;

        loadQuestions();
        buildUI();
        displayQuestion();
        startTimer();
    }

    private void loadQuestions() {
        questions = new Question[]{
            new Question(
                "What is the default value of an int variable in Java?",
                new String[]{"null", "0", "1", "undefined"},
                1
            ),
            new Question(
                "Which keyword is used to inherit a class in Java?",
                new String[]{"implements", "inherits", "extends", "super"},
                2
            ),
            new Question(
                "Which data structure follows the LIFO principle?",
                new String[]{"Queue", "Stack", "LinkedList", "Array"},
                1
            ),
            new Question(
                "What does JVM stand for?",
                new String[]{"Java Virtual Machine", "Java Variable Method", "Java Verified Module", "Just Variable Memory"},
                0
            ),
            new Question(
                "Which method is the entry point of a Java program?",
                new String[]{"start()", "run()", "init()", "main()"},
                3
            ),
            new Question(
                "What is the size of a float in Java?",
                new String[]{"2 bytes", "4 bytes", "8 bytes", "16 bytes"},
                1
            ),
            new Question(
                "Which collection class allows duplicate elements?",
                new String[]{"HashSet", "TreeSet", "LinkedHashSet", "ArrayList"},
                3
            ),
            new Question(
                "What is the parent class of all classes in Java?",
                new String[]{"Base", "Object", "Root", "Super"},
                1
            ),
            new Question(
                "Which keyword prevents a method from being overridden?",
                new String[]{"static", "private", "final", "abstract"},
                2
            ),
            new Question(
                "What does SQL stand for?",
                new String[]{"Structured Query Language", "Simple Query Logic", "Standard Quick Language", "Sequential Query List"},
                0
            )
        };
    }

    private void buildUI() {
        setTitle("Quiz Application");
        setSize(620, 460);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(new Color(245, 247, 250));
        mainPanel.setLayout(null);
        setContentPane(mainPanel);

        JPanel headerPanel = new JPanel(null);
        headerPanel.setBounds(0, 0, 620, 60);
        headerPanel.setBackground(new Color(30, 80, 160));
        mainPanel.add(headerPanel);

        questionNumberLabel = new JLabel("Question 1 of " + questions.length);
        questionNumberLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        questionNumberLabel.setForeground(Color.WHITE);
        questionNumberLabel.setBounds(20, 18, 300, 24);
        headerPanel.add(questionNumberLabel);

        timerLabel = new JLabel("Time: 30s");
        timerLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        timerLabel.setForeground(new Color(255, 220, 100));
        timerLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        timerLabel.setBounds(300, 18, 300, 24);
        headerPanel.add(timerLabel);

        JPanel questionPanel = new JPanel(null);
        questionPanel.setBounds(20, 75, 580, 90);
        questionPanel.setBackground(Color.WHITE);
        questionPanel.setBorder(BorderFactory.createLineBorder(new Color(210, 218, 232), 1));
        mainPanel.add(questionPanel);

        questionTextLabel = new JLabel();
        questionTextLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        questionTextLabel.setForeground(new Color(30, 40, 60));
        questionTextLabel.setBounds(16, 12, 548, 66);
        questionTextLabel.setVerticalAlignment(SwingConstants.TOP);
        questionPanel.add(questionTextLabel);

        optionsPanel = new JPanel(null);
        optionsPanel.setBounds(20, 178, 580, 196);
        optionsPanel.setBackground(new Color(245, 247, 250));
        mainPanel.add(optionsPanel);

        buttonGroup = new ButtonGroup();
        optionButtons = new JRadioButton[4];

        for (int i = 0; i < 4; i++) {
            optionButtons[i] = new JRadioButton();
            optionButtons[i].setFont(new Font("Segoe UI", Font.PLAIN, 14));
            optionButtons[i].setForeground(new Color(40, 50, 70));
            optionButtons[i].setBackground(Color.WHITE);
            optionButtons[i].setBounds(0, i * 46, 580, 40);
            optionButtons[i].setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 218, 232), 1),
                BorderFactory.createEmptyBorder(6, 14, 6, 14)
            ));
            optionButtons[i].setFocusPainted(false);
            optionButtons[i].setCursor(new Cursor(Cursor.HAND_CURSOR));
            buttonGroup.add(optionButtons[i]);
            optionsPanel.add(optionButtons[i]);
        }

        nextButton = new JButton("Next →");
        nextButton.setBounds(460, 390, 140, 38);
        nextButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        nextButton.setBackground(new Color(30, 80, 160));
        nextButton.setForeground(Color.WHITE);
        nextButton.setFocusPainted(false);
        nextButton.setBorderPainted(false);
        nextButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        mainPanel.add(nextButton);

        nextButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                moveToNext();
            }
        });

        setVisible(true);
    }

    private void displayQuestion() {
        Question q = questions[currentIndex];

        questionNumberLabel.setText("Question " + (currentIndex + 1) + " of " + questions.length);

        String wrapped = "<html><body style='width:520px'>" + q.getQuestionText() + "</body></html>";
        questionTextLabel.setText(wrapped);

        String[] opts = q.getOptions();
        String[] labels = {"A", "B", "C", "D"};
        for (int i = 0; i < 4; i++) {
            optionButtons[i].setText(labels[i] + ".  " + opts[i]);
            optionButtons[i].setSelected(false);
            optionButtons[i].setBackground(Color.WHITE);
        }

        buttonGroup.clearSelection();

        if (currentIndex == questions.length - 1) {
            nextButton.setText("Finish");
        } else {
            nextButton.setText("Next →");
        }
    }

    private void startTimer() {
        timeLeft = 30;
        timerLabel.setText("Time: " + timeLeft + "s");
        timerLabel.setForeground(new Color(255, 220, 100));

        countdownTimer = new javax.swing.Timer(1000, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                timeLeft--;
                timerLabel.setText("Time: " + timeLeft + "s");

                if (timeLeft <= 10) {
                    timerLabel.setForeground(new Color(255, 100, 80));
                }

                if (timeLeft <= 0) {
                    moveToNext();
                }
            }
        });
        countdownTimer.start();
    }

    private void moveToNext() {
        countdownTimer.stop();

        int selectedIndex = getSelectedIndex();
        if (selectedIndex == questions[currentIndex].getCorrectOptionIndex()) {
            score++;
        }

        currentIndex++;

        if (currentIndex >= questions.length) {
            dispose();
            new ResultFrame(username, score, questions.length);
        } else {
            displayQuestion();
            startTimer();
        }
    }

    private int getSelectedIndex() {
        for (int i = 0; i < 4; i++) {
            if (optionButtons[i].isSelected()) {
                return i;
            }
        }
        return -1;
    }
}
