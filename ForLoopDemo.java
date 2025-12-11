public class ForLoopDemo {
    public static void main(String[] args) {

        System.out.println("=== For Loop Mastery ===\n");

        // 1. Basic counting 1 to 10
        System.out.println("1. Counting 1 to 10:");
        for (int i = 1; i <= 10; i++) {
            System.out.print(i + " ");
        }
        System.out.println("\n");

        // 2. Countdown with step
        System.out.println("2. Countdown from 10 to 1:");
        for (int i = 10; i >= 1; i--) {
            System.out.print(i + " ");
        }
        System.out.println(" → Blast off!\n");

        // 3. Even numbers only
        System.out.println("3. Even numbers 2 to 20:");
        for (int i = 2; i <= 20; i += 2) {
            System.out.print(i + " ");
        }
        System.out.println("\n");

        // 4. Multiplication table of 5
        System.out.println("4. Multiplication Table of 5:");
        for (int i = 1; i <= 10; i++) {
            System.out.println("5 × " + i + " = " + (5 * i));
        }
        System.out.println();

        // 5. Print a triangle pattern
        System.out.println("5. Cool Triangle Pattern:");
        for (int row = 1; row <= 8; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print("* ");
            }
            System.out.println();  // new line after each row
        }
        System.out.println();

        // 6. Enhanced for loop (for arrays)
        System.out.println("6. Enhanced For Loop with Array:");
        String[] fruits = {"Apple", "Banana", "Mango", "Orange", "Grape"};

        for (String fruit : fruits) {
            System.out.println("I love " + fruit);
        }

        // Bonus: Find sum of first 10 numbers
        int sum = 0;
        for (int i = 1; i <= 10; i++) {
            sum += i;
        }
        System.out.println("\nBonus → Sum of 1 to 10 = " + sum);

        System.out.println("\nYou just became a for-loop ninja!");
    }
}
