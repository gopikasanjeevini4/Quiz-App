// Question.java
public class Question {
    String questionText;
    String optionA;
    String optionB;
    String optionC;
    String optionD;
    String correctAnswer; // "A", "B", "C" or "D"

    Question(String questionText, String optionA, String optionB,
             String optionC, String optionD, String correctAnswer) {
        this.questionText = questionText;
        this.optionA = optionA;
        this.optionB = optionB;
        this.optionC = optionC;
        this.optionD = optionD;
        this.correctAnswer = correctAnswer;
    }

    void display(int number) {
        System.out.println("\nQ" + number + ". " + questionText);
        System.out.println("  A. " + optionA);
        System.out.println("  B. " + optionB);
        System.out.println("  C. " + optionC);
        System.out.println("  D. " + optionD);
        System.out.print("Your Answer (A/B/C/D): ");
    }

    boolean isCorrect(String answer) {
        return correctAnswer.equalsIgnoreCase(answer.trim());
    }
}