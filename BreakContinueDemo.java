public class BreakContinueDemo {
    public static void main(String[] args) {

        System.out.println("=== break & continue Mastery ===\n");

        // 1. break – exits the loop completely
        System.out.println("1. Finding the first multiple of 7 (stop immediately):");
        for (int i = 1; i <= 20; i++) {
            if (i % 7 == 0) {
                System.out.println("Found first multiple of 7: " + i);
                break;                     // jump out of the loop right now
            }
            System.out.print(i + " ");
        }
        System.out.println("\nLoop ended because of break!\n");

        // 2. continue – skips the rest of current iteration
        System.out.println("2. Print only odd numbers (skip even ones):");
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {
                continue;                  // skip even numbers
            }
            System.out.print(i + " ");
        }
        System.out.println("\n");

        // 3. Skip multiples of 3 AND stop at 25
        System.out.println("3. Numbers 1–30: skip multiples of 3, stop at 25:");
        for (int i = 1; i <= 30; i++) {
            if (i % 3 == 0) {
                continue;                  // skip 3,6,9,12...
            }
            if (i > 25) {
                System.out.println("\nReached >25 → stopping!");
                break;
            }
            System.out.print(i + " ");
        }
        System.out.println("\n");

        // 4. Real-life example: validate password (max 3 attempts)
        System.out.println("4. Password checker (3 attempts only):");
        String correctPassword = "java123";
        String input;
        int attempts = 0;

        while (attempts < 3) {
            attempts++;
            System.out.print("Attempt " + attempts + " - Enter password: ");
            // In real programs you'd use Scanner, but here we simulate:
            // Replace this line with actual input if you want
            input = "java123"; // change to "java123" to test success

            if (input.equals(correctPassword)) {
                System.out.println("Access granted!");
                break;                                 // success → exit
            } else {
                System.out.println("Wrong password!");
                if (attempts == 3) {
                    System.out.println("Too many attempts. Locked out!");
                }
                continue;                              // try again
            }
        }

        // Mini Challenge (uncomment to try)
        System.out.println("\nMini Challenge: Print this pattern using continue only");
        // Expected output:
        // 1 
        // 2 2 
        // 3 3 3 
        // 4 4 4 4 
        // 5 5 5 5 5

        for (int row = 1; row <= 5; row++) {
            for (int col = 1; col <= 5; col++) {
                if (col > row) {
                    continue;
                }
                System.out.print(row + " ");
            }
            System.out.println();
        }

        System.out.println("\nYou now fully understand break & continue!");
    }
}
