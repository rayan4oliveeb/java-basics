import java.util.Random;
import java.util.Scanner;

public class WhileLoopDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.println("=== While & Do-While Mastery ===\n");

        // 1. Simple while loop – count 1 to 10
        System.out.println("1. While loop – counting 1 to 10:");
        int i = 1;
        while (i <= 10) {
            System.out.print(i + " ");
            i++;
        }
        System.out.println("\n");

        // 2. While loop with user input – keep asking until valid
        System.out.println("2. Enter numbers until you type a negative one:");
        int num;
        do {
            System.out.print("Enter a positive number (negative to stop): ");
            num = sc.nextInt();
            if (num >= 0) {
                System.out.println("You entered: " + num);
            }
        } while (num >= 0);
        System.out.println("Loop ended because you entered a negative number!\n");

        // 3. Do-while – runs at least once
        System.out.println("3. Do-while example (menu):");
        char choice;
        do {
            System.out.println("Do you want to continue? (y/n)");
            choice = sc.next().charAt(0);
        } while (choice == 'y' || choice == 'Y');
        System.out.println("Thanks for playing!\n");

        // 4. FUN NUMBER GUESSING GAME using while
        System.out.println("4. Let's play a guessing game!");
        int secret = rand.nextInt(1, 21);  // random number 1–20
        int guess;
        int attempts = 0;

        System.out.println("I'm thinking of a number between 1 and 20.");

        while (true) {
            System.out.print("Enter your guess: ");
            guess = sc.nextInt();
            attempts++;

            if (guess == secret) {
                System.out.println("Congratulations! You got it in " + attempts + " attempts!");
                break;  // exit the loop
            } else if (guess < secret) {
                System.out.println("Too low! Try again.");
            } else {
                System.out.println("Too high! Try again.");
            }
        }

        System.out.println("\nYou are now a while-loop master!");
    }
}