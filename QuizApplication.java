import java.util.*;
import java.io.*;

/*
  Simple Console Quiz Application
  - Single file for beginners
  - Run with: javac QuizApplication.java  then  java QuizApplication
*/

class Question {
    private String text;
    private String[] options; // length 4 (A-D)
    private int correctIndex; // 0..3

    public Question(String text, String[] options, int correctIndex) {
        this.text = text;
        this.options = options;
        this.correctIndex = correctIndex;
    }

    public void display() {
        System.out.println(text);
        char c = 'A';
        for (int i = 0; i < options.length; i++) {
            System.out.println("  " + (char)(c + i) + ". " + options[i]);
        }
    }

    public boolean isCorrect(char userChoice) {
        int idx = Character.toUpperCase(userChoice) - 'A';
        return idx == correctIndex;
    }

    public char getCorrectLetter() {
        return (char)('A' + correctIndex);
    }

    public String getCorrectText() {
        return options[correctIndex];
    }
}

public class QuizApplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("====================================");
        System.out.println("   Welcome to the Quiz Application  ");
        System.out.println("====================================");
        System.out.println("Rules: Enter A, B, C or D for each question. Press Enter to submit.\n");

        // Load questions (hard-coded for now)
        List<Question> questions = loadSampleQuestions();

        boolean playAgain = true;
        while (playAgain) {
            Collections.shuffle(questions); // randomize order
            int score = 0;
            for (int i = 0; i < questions.size(); i++) {
                Question q = questions.get(i);
                System.out.println("Question " + (i + 1) + ":");
                q.display();
                char answer = askForAnswer(sc);
                if (q.isCorrect(answer)) {
                    System.out.println("Correct!\n");
                    score++;
                } else {
                    System.out.println("Wrong!");
                    System.out.println("Correct answer: " + q.getCorrectLetter() + ". " + q.getCorrectText() + "\n");
                }
            }

            System.out.println("Quiz finished! Your score: " + score + " / " + questions.size());
            double percent = (100.0 * score) / questions.size();
            System.out.println(String.format("You scored: %.1f%%", percent));

            // Ask to play again
            System.out.print("Play again? (Y/N): ");
            String line = sc.nextLine().trim();
            if (line.length() == 0 || Character.toUpperCase(line.charAt(0)) != 'Y') {
                playAgain = false;
            }
            System.out.println();
        }

        System.out.println("Thanks for playing! Goodbye 👋");
        sc.close();
    }

    // Helper: ask user for A/B/C/D and validate
    private static char askForAnswer(Scanner sc) {
        while (true) {
            System.out.print("Your answer (A/B/C/D): ");
            String input = sc.nextLine().trim();
            if (input.length() == 0) {
                System.out.println("Please enter A, B, C or D.");
                continue;
            }
            char c = Character.toUpperCase(input.charAt(0));
            if (c >= 'A' && c <= 'D') return c;
            System.out.println("Invalid input. Enter A, B, C or D.");
        }
    }

    // Create and return a list of sample questions
    private static List<Question> loadSampleQuestions() {
        List<Question> list = new ArrayList<>();
        list.add(new Question("Which language runs in a web browser?",
                new String[] {"C", "Java", "Python", "JavaScript"}, 3));
        list.add(new Question("Which company developed the Java language?",
                new String[] {"Microsoft", "Apple", "Sun Microsystems", "Google"}, 2));
        list.add(new Question("What does OOP stand for?",
                new String[] {"Only Objects Programming", "Object-Oriented Programming", "Open-Source Programming", "Overloaded Programming"}, 1));
        list.add(new Question("Which data structure uses LIFO?",
                new String[] {"Queue", "Tree", "Stack", "Graph"}, 2));
        list.add(new Question("What does JVM stand for?",
                new String[] {"Java Virtual Machine", "Java Very Much", "Just Virtual Machine", "Java Visual Machine"}, 0));
        return list;
    }
}
