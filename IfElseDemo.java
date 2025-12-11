import java.util.Scanner;   // ← needed for user input

public class IfElseDemo {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=== If-Else Hands-On ===\n");

        // Example 1: Simple age checker
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        if (age >= 18) {
            System.out.println("You are an adult!");
        } else if (age >= 13) {
            System.out.println("You are a teenager.");
        } else if (age >= 0) {
            System.out.println("You are a kid.");
        } else {
            System.out.println("Invalid age!");
        }

        // Example 2: Grade system
        System.out.print("\nEnter your marks (0-100): ");
        int marks = scanner.nextInt();

        if (marks >= 90 && marks <= 100) {
            System.out.println("Grade: A+ Excellent!");
        } else if (marks >= 80) {
            System.out.println("Grade: A Very Good");
        } else if (marks >= 70) {
            System.out.println("Grade: B Good");

        } else if (marks >= 60) {
            System.out.println("Grade: C Average");
        } else if (marks >= 0) {
            System.out.println("Grade: F Fail - Study harder!");
        } else {
            System.out.println("Invalid marks entered!");
        }

        // Example 3: Ternary operator (short if-else)
        String status = (age >= 18) ? "Adult" : "Minor";
        System.out.println("\nUsing ternary operator → You are: " + status);

        // Bonus: Nested if
        System.out.print("\nAre you a student? (yes/no): ");
        scanner.nextLine(); // clear the buffer
        String answer = scanner.nextLine().toLowerCase();

        if (age >= 18) {
            if (answer.equals("yes")) {
                System.out.println("You are an adult student!");
            } else {
                System.out.println("You are an adult but not a student.");
            }
        }

        System.out.println("\nWell done! You just mastered if-else");
    }
}