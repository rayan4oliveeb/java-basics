import java.util.Scanner;

public class SwitchDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("=== Switch Statement Hands-On ===\n");

        // ───── Example 1: Day of the week (Modern switch (Java 14+) ─────
        System.out.print("Enter a number (1-7) for the day: ");
        int day = sc.nextInt();

        String dayName = switch (day) {
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            case 4 -> "Thursday";
            case 5 -> "Friday";
            case 6 -> "Saturday";
            case 7 -> "Sunday";
            default -> "Invalid day! Please enter 1–7";
        };

        System.out.println("→ " + dayName);

        // ───── Example 2: Simple calculator using classic switch ─────
        System.out.println("\nMini Calculator");
        System.out.print("Enter first number: ");
        double num1 = sc.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = sc.nextDouble();

        System.out.print("Choose operation (+ - * /): ");
        char op = sc.next().charAt(0);

        double result;

        switch (op) {
            case '+' -> result = num1 + num2;
            case '-' -> result = num1 - num2;
            case '*' -> result = num1 * num2;
            case '/' -> {
                if (num2 != 0) {
                    result = num1 / num2;
                } else {
                    System.out.println("Error: Cannot divide by zero!");
                    return; // exit the program
                }
            }
            default -> {
                System.out.println("Invalid operator!");
                return;
            }
        }

        System.out.println(num1 + " " + op + " " + num2 + " = " + result);

        // ───── Example 3: Grade letter using switch expression ─────
        System.out.print("\nEnter your grade letter (A/B/C/D/F): ");
        char grade = sc.next().toUpperCase().charAt(0);

        String message = switch (grade) {
            case 'A' -> "Excellent!";
            case 'B' -> "Good job!";
            case 'C' -> "Not bad, keep improving";
            case 'D' -> "You passed… barely";
            case 'F' -> "Failed – study harder next time";
            default  -> "Invalid grade";
        };

        System.out.println(message);

        System.out.println("\nYou just mastered both old and new switch styles!");
    }
}