// Main.java
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static ArrayList<Question> questions = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    static int score = 0;

    public static void main(String[] args) {

        loadQuestions();

        System.out.println("================================");
        System.out.println("      Welcome to Quiz App!      ");
        System.out.println("================================");
        System.out.println("Total Questions  : " + questions.size());
        System.out.println("Each Question    : 10 points");
        System.out.println("Time per Question: 30 seconds");
        System.out.println("================================");
        System.out.print("\nEnter your name: ");
        String name = scanner.nextLine();

        System.out.println("\nGood luck " + name + "! Press Enter to start...");
        scanner.nextLine();

        startQuiz(name);
    }

    static void loadQuestions() {
        questions.add(new Question(
            "What is the size of int in Java?",
            "8 bits", "16 bits", "32 bits", "64 bits", "C"));

        questions.add(new Question(
            "Which keyword is used to inherit a class in Java?",
            "implements", "extends", "inherits", "super", "B"));

        questions.add(new Question(
            "What is the default value of a boolean in Java?",
            "true", "false", "0", "null", "B"));

        questions.add(new Question(
            "Which collection allows duplicate values?",
            "Set", "Map", "List", "None", "C"));

        questions.add(new Question(
            "What does JVM stand for?",
            "Java Virtual Machine",
            "Java Variable Method",
            "Java Verified Module",
            "Just Virtual Memory", "A"));

        questions.add(new Question(
            "Which method is the entry point of a Java program?",
            "start()", "run()", "main()", "init()", "C"));

        questions.add(new Question(
            "What is the parent class of all classes in Java?",
            "Base", "Super", "Object", "Root", "C"));

        questions.add(new Question(
            "Which keyword is used to handle exceptions?",
            "catch", "try", "throw", "All of the above", "D"));

        questions.add(new Question(
            "What is the size of a char in Java?",
            "8 bits", "16 bits", "32 bits", "64 bits", "B"));

        questions.add(new Question(
            "Which of these is not a Java access modifier?",
            "public", "private", "protected", "friend", "D"));
    }

    static void startQuiz(String name) {
        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);

            // start timer
            Timer timer = new Timer(30);
            timer.setDaemon(true);
            timer.start();

            // display the question
            q.display(i + 1);

            // get user answer
            String answer = scanner.nextLine().trim().toUpperCase();

            // stop timer
            timer.stopTimer();

            // check if answer is valid
            if (!answer.equals("A") && !answer.equals("B") &&
                !answer.equals("C") && !answer.equals("D")) {
                System.out.println("Invalid answer! Skipping question.");
                continue;
            }

            // check if correct
            if (q.isCorrect(answer)) {
                System.out.println("Correct! +10 points");
                score += 10;
            } else {
                System.out.println("Wrong! Correct answer was: " + q.correctAnswer);
            }

            System.out.println("Current Score: " + score);
        }

        showResult(name);
    }

    static void showResult(String name) {
        int total = questions.size() * 10;
        double percentage = ((double) score / total) * 100;
        String grade;

        if (percentage >= 90) {
            grade = "A+ Outstanding!";
        } else if (percentage >= 80) {
            grade = "A  Excellent!";
        } else if (percentage >= 70) {
            grade = "B  Good Job!";
        } else if (percentage >= 60) {
            grade = "C  Average";
        } else if (percentage >= 50) {
            grade = "D  Need Practice";
        } else {
            grade = "F  Keep Trying!";
        }

        int highScore = loadHighScore();
        saveHighScore(score);

        System.out.println("\n================================");
        System.out.println("         QUIZ COMPLETE!         ");
        System.out.println("================================");
        System.out.println("  Player    : " + name);
        System.out.println("  Score     : " + score + " / " + total);
        System.out.println("  Percent   : " + String.format("%.1f", percentage) + "%");
        System.out.println("  Grade     : " + grade);
        System.out.println("  High Score: " + Math.max(highScore, score));
        System.out.println("================================");
    }

    static int loadHighScore() {
        try {
            File file = new File("highscore.txt");
            if (!file.exists()) return 0;
            BufferedReader br = new BufferedReader(new FileReader(file));
            int highScore = Integer.parseInt(br.readLine().trim());
            br.close();
            return highScore;
        } catch (IOException e) {
            return 0;
        }
    }

    static void saveHighScore(int newScore) {
        try {
            int current = loadHighScore();
            if (newScore > current) {
                FileWriter fw = new FileWriter("highscore.txt");
                fw.write(String.valueOf(newScore));
                fw.close();
                System.out.println("  New High Score saved: " + newScore);
            }
        } catch (IOException e) {
            System.out.println("Error saving high score: " + e.getMessage());
        }
    }
}

// Timer class — outside Main class
class Timer extends Thread {
    int seconds;
    boolean stopped = false;

    Timer(int seconds) {
        this.seconds = seconds;
    }

    public void run() {
        try {
            for (int i = seconds; i > 0; i--) {
                if (stopped) return;
                if (i == 10) {
                    System.out.println("\n  10 seconds left!");
                }
                Thread.sleep(1000);
            }
            if (!stopped) {
                System.out.println("\n  Time is up! Moving to next question.");
            }
        } catch (InterruptedException e) {
            // timer stopped
        }
    }

    public void stopTimer() {
        stopped = true;
        this.interrupt();
    }
}