import java.util.Arrays;

public class ArraysDemo {
    public static void main(String[] args) {

        System.out.println("=== Java Arrays – Full Mastery ===\n");

        // 1. Declare and initialize a 1D array
        int[] scores = {85, 92, 78, 96, 88};
        String[] names = {"Alex", "Emma", "John", "Sara"};

        System.out.println("1. Our class scores: " + Arrays.toString(scores));
        System.out.println("   Students: " + Arrays.toString(names));
        System.out.println("   Total students: " + names.length + "\n");

        // 2. Access and modify elements
        System.out.println("2. Accessing & Modifying:");
        System.out.println("First score: " + scores[0]);
        System.out.println("Last student: " + names[names.length - 1]);

        scores[2] = 99;  // John improved!
        System.out.println("After John scores 99: " + Arrays.toString(scores));
        System.out.println();

        // 3. Loop through array – two ways
        System.out.println("3. Looping through scores:");

        // Classic for loop (with index)
        System.out.print("   Classic loop: ");
        for (int i = 0; i < scores.length; i++) {
            System.out.print(scores[i] + " ");
        }

        // Enhanced for loop (cleaner!)
        System.out.print("\n   Enhanced loop: ");
        for (int score : scores) {
            System.out.print(score + " ");
        }
        System.out.println("\n");

        // 4. Find highest & lowest + average
        int max = scores[0];
        int min = scores[0];
        int sum = 0;

        for (int s : scores) {
            if (s > max) max = s;
            if (s < min) min = s;
            sum += s;
        }
        double average = (double) sum / scores.length;

        System.out.println("4. Statistics:");
        System.out.println("   Highest score : " + max);
        System.out.println("   Lowest score  : " + min);
        System.out.println("   Average       : " + String.format("%.2f", average));
        System.out.println();

        // 5. 2D Array – marks of 3 students in 4 subjects
        System.out.println("5. 2D Array Example (3 students × 4 subjects):");
        int[][] marks = {
            {88, 75, 90, 82},  // Student 1
            {95, 88, 91, 87},  // Student 2
            {70, 85, 78, 92}   // Student 3
        };

        String[] subjects = {"Math", "Science", "English", "History"};

        for (int student = 0; student < marks.length; student++) {
            System.out.println("Student " + (student + 1) + " marks:");
            for (int sub = 0; sub < marks[student].length; sub++) {
                System.out.println("   " + subjects[sub] + ": " + marks[student][sub]);
            }
            System.out.println();
        }

        // Final Celebration
        System.out.println("CONGRATULATIONS!");
        System.out.println("You have officially completed ALL 9 core Java topics:");
        System.out.println("   Data Types • Operators • Variables • If-Else • Switch");
        System.out.println("   For • While • break/continue • Arrays");
        System.out.println("\nYou're now ready for Methods, Classes, and OOP!");
    }
}
