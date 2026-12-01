
import java.util.Scanner;

public class QuizApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Welcome Screen
        System.out.println("================================");
        System.out.println("       JAVA QUIZ APPLICATION");
        System.out.println("================================");

        System.out.println("Welcome to the Quiz!");

        System.out.println("1. Start Quiz");
        System.out.println("2. Exit");

        System.out.print("Enter Your Choice: ");
        int userChoice = sc.nextInt();

        if (userChoice == 2) {
            System.out.println("Thank you for using Quiz Application!");
            sc.close();
            return;
        }
        else if (userChoice != 1) {
            System.out.println("Invalid Choice!");
            sc.close();
            return;
        }

        System.out.println("Quiz Started!");

        // Questions
        String[] questions = {
            "Which of the following is not a primitive data type in Java?",
            "What is the default value of an instance variable of type int?",
            "Which keyword is used to inherit a class in Java?",
            "Which collection does not allow duplicate elements?",
            "Which method is the entry point of a Java program?",
            "What does the static keyword mean?",
            "Which interface is implemented by HashMap's keySet() method result?"
        };

        // Options
        String[][] options = {
            {"int", "float", "String", "char"},
            {"null", "0", "1", "garbage value"},
            {"implements", "extends", "inherits", "super"},
            {"ArrayList", "LinkedList", "HashSet", "Vector"},
            {"start()", "run()", "main()", "init()"},
            {"Object-specific member", "Class-level member", "Constant variable", "Private member"},
            {"List", "Set", "Queue", "Map"}
        };

        // Correct Answers
        char[] answers = {'C', 'B', 'B', 'C', 'C', 'B', 'B'};

        // Score Variables
        int score = 0;
        int wrongAnswers = 0;

        // Display Questions and Check Answers
        for (int i = 0; i < questions.length; i++) {

            System.out.println("--------------------------------");

            System.out.println("Q" + (i + 1) + ". " + questions[i]);

            for (int j = 0; j < options[i].length; j++) {

                System.out.println((char)('A' + j) + ". " + options[i][j]);

            }

            System.out.print("Enter your answer (A/B/C/D): ");

            char userAnswer = sc.next().toUpperCase().charAt(0);

            if (userAnswer == answers[i]) {

                System.out.println("Correct Answer!");
                score++;

            }
            else {

                System.out.println("Wrong Answer!");
                wrongAnswers++;

            }
        }

        // Final Result
        int totalQuestions = questions.length;

        double percentage = (score * 100.0) / totalQuestions;

        System.out.println("================================");
        System.out.println("          QUIZ RESULT");
        System.out.println("================================");

        System.out.println("Total Questions : " + totalQuestions);
        System.out.println("Correct Answers : " + score);
        System.out.println("Wrong Answers   : " + wrongAnswers);
        System.out.println("Final Score     : " + score + "/" + totalQuestions);

        System.out.printf("Percentage      : %.2f%%\n", percentage);

        System.out.println("================================");

        if (percentage >= 80) {
            System.out.println("Excellent Performance!");
        }
        else if (percentage >= 60) {
            System.out.println("Good Performance!");
        }
        else if (percentage >= 40) {
            System.out.println("Average Performance!");
        }
        else {
            System.out.println("Keep Practicing!");
        }

        System.out.println("Thank you for playing!");

        sc.close();
    }
}
