import java.util.Scanner;

public class QuizGame {

    public static void main(String[] args) {

        // Create Scanner object to read user input
        Scanner input = new Scanner(System.in);

        // Array of questions
        String[] questions = {
                "1. Which programming language is used for Android development?",
                "2. What does CPU stand for?",
                "3. Which data type is used to store true/false values in Java?",
                "4. Which symbol is used for single-line comments in Java?",
                "5. Which company developed Java?"
        };

        // Array of options (A, B, C, D)
        String[] options = {
                "A. Python  B. Java  C. Swift  D. C#",
                "A. Central Processing Unit  B. Control Program Utility  C. Computer Peripheral Unit  D. Central Program Unit",
                "A. int  B. double  C. boolean  D. char",
                "A. /* */  B. <!-- -->  C. //  D. #",
                "A. Microsoft  B. Oracle  C. Sun Microsystems  D. IBM"
        };

        // Correct answers
        char[] correctAnswers = {'B', 'A', 'C', 'C', 'C'};

        int score = 0; // To count correct answers

        System.out.println("===== SIMPLE QUIZ GAME =====");
        System.out.println("Type A, B, C, or D for your answer.\n");

        // Loop through all 5 questions
        for (int i = 0; i < questions.length; i++) {

            System.out.println(questions[i]);
            System.out.println(options[i]);

            char userAnswer;

            while (true) {  // Input validation loop
                System.out.print("Enter your answer: ");
                String answer = input.nextLine().trim().toUpperCase();

                // Validate input using if
                if (answer.length() == 1 && "ABCD".contains(answer)) {
                    userAnswer = answer.charAt(0);
                    break;
                } else {
                    System.out.println("Invalid input! Please enter A, B, C, or D.");
                }
            }

            // Use switch case to compare answers
            switch (userAnswer) {
                case 'A':
                case 'B':
                case 'C':
                case 'D':
                    if (userAnswer == correctAnswers[i]) {
                        System.out.println("Correct!\n");
                        score++;
                    } else {
                        System.out.println("Wrong! The correct answer was: " + correctAnswers[i] + "\n");
                    }
                    break;
                default:
                    System.out.println("Unexpected error.");
                    break;
            }
        }

        // Calculate final score percentage
        double percentage = (score / 5.0) * 100;

        System.out.println("===== QUIZ COMPLETED =====");
        System.out.println("Total Correct Answers: " + score + "/5");
        System.out.printf("Final Score: %.2f%%\n", percentage);

        input.close(); // Close scanner
    }
}
