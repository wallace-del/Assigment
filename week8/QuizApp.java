package week8;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class QuizApp extends JFrame implements ActionListener {

    JLabel question, timerLabel, scoreLabel;
    JRadioButton[] options = new JRadioButton[4];
    ButtonGroup group;
    JButton next;

    String[][] questions = {
        {"Java is?","Language","Animal","Car","Food","0"},
        {"2+2?","3","4","5","6","1"},
        {"HTML stands for?","Hyper Text Markup Language","High Tool","None","Code","0"},
        {"OOP means?","Object Oriented Programming","Only One","Other","None","0"},
        {"JVM is?","Java Virtual Machine","Tool","Code","None","0"}
    };

    int index = 0, score = 0, time = 60;
    Timer timer;

    public QuizApp() {
        setTitle("Java Quiz");
        setSize(500,300);
        setLayout(new BorderLayout());

        question = new JLabel();
        add(question, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridLayout(4,1));
        group = new ButtonGroup();

        for(int i=0;i<4;i++){
            options[i] = new JRadioButton();
            group.add(options[i]);
            center.add(options[i]);
        }

        add(center, BorderLayout.CENTER);

        JPanel bottom = new JPanel();
        next = new JButton("Next");
        next.addActionListener(this);

        timerLabel = new JLabel("Time: 60");
        scoreLabel = new JLabel("Score: 0");

        bottom.add(timerLabel);
        bottom.add(scoreLabel);
        bottom.add(next);

        add(bottom, BorderLayout.SOUTH);

        loadQuestion();

        timer = new Timer(1000, e -> {
            time--;
            timerLabel.setText("Time: " + time);
            if(time == 0){
                next.doClick();
            }
        });
        timer.start();

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    void loadQuestion(){
        if(index < questions.length){
            question.setText(questions[index][0]);
            for(int i=0;i<4;i++){
                options[i].setText(questions[index][i+1]);
            }
            group.clearSelection();
            time = 60;
        } else {
            timer.stop();
            JOptionPane.showMessageDialog(this,"Final Score: " + score);
            int choice = JOptionPane.showConfirmDialog(this,"Restart?");
            if(choice == 0){
                index = 0; score = 0;
                loadQuestion();
                timer.start();
            } else System.exit(0);
        }
    }

    public void actionPerformed(ActionEvent e) {

        int correct = Integer.parseInt(questions[index][5]);

        if(options[correct].isSelected()){
            score++;
        }

        scoreLabel.setText("Score: " + score);
        index++;
        loadQuestion();
    }

    public static void main(String[] args) {
        new QuizApp();
    }
}