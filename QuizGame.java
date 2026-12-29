import java.util.Scanner;

public class QuizGame {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] questions = {
            "Which keyword is used to create a class in Java?",
            "Which method is the starting point of a Java program?",
            "Which symbol is used to end a statement in Java?"
        };

        String[][] options = {
            {"1. class", "2. new", "3. int", "4. void"},
            {"1. start()", "2. run()", "3. main()", "4. begin()"},
            {"1. .", "2. ;", "3. :", "4. ,"}
        };

        int[] answers = {1, 3, 2};
        int score = 0;

        System.out.println("=== Quiz Game ===");

        for (int i = 0; i < questions.length; i++) {
            System.out.println();
            System.out.println("Q" + (i + 1) + ". " + questions[i]);

            for (int j = 0; j < options[i].length; j++) {
                System.out.println(options[i][j]);
            }

            System.out.print("Your answer (1-4): ");
            int choice = scanner.nextInt();

            if (choice == answers[i]) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Wrong! Correct answer: " + answers[i]);
            }
        }

        System.out.println();
        System.out.println("Your score: " + score + " / " + questions.length);

        scanner.close();
    }
}