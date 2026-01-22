import java.util.Scanner;

public class QuizApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] questions = {
            "What is the capital of France?",
            "Which language is used for web development?",
            "What is 5 + 3?"
        };

        String[][] options = {
            {"A) Paris", "B) London", "C) Rome", "D) Berlin"},
            {"A) Python", "B) JavaScript", "C) C++", "D) Java"},
            {"A) 5", "B) 8", "C) 10", "D) 7"}
        };

        char[] answers = {'A', 'B', 'B'};
        int score = 0;

        System.out.println("----- Welcome to the Quiz App -----\n");

        for (int i = 0; i < questions.length; i++) {
            System.out.println("Q" + (i + 1) + ": " + questions[i]);
            for (String option : options[i]) {
                System.out.println(option);
            }

            System.out.print("Your answer (A/B/C/D): ");
            char userAns = sc.next().toUpperCase().charAt(0);

            if (userAns == answers[i]) {
                System.out.println("✅ Correct!\n");
                score++;
            } else {
                System.out.println("❌ Wrong! Correct answer: " + answers[i] + "\n");
            }
        }

        System.out.println("🎉 Quiz Completed! Your Score: " + score + "/" + questions.length);
        sc.close();
    }
}
