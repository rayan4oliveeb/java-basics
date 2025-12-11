public class Operators {
    public static void main(String[] args) {

        System.out.println("=== Java Operators Hands-On ===\n");

        int a = 10;
        int b = 2;

        // 1. Arithmetic Operators
        System.out.println("1. Arithmetic Operators");
        System.out.println("a = " + a + ", b = " + b);
        System.out.println("a + b = " + (a + b));   // 13
        System.out.println("a - b = " + (a - b));   // 7
        System.out.println("a * b = " + (a * b));   // 30
        System.out.println("a / b = " + (a / b));   // 3  → integer division!
        System.out.println("a % b = " + (a % b));   // 1  → remainder
        System.out.println();

        // 2. Increment & Decrement
        System.out.println("2. Increment / Decrement");
        System.out.println("a = " + a);             // 10
        a++;                                        // a becomes 11
        System.out.println("after a++ → " + a);
        ++a;                                        // a becomes 12
        System.out.println("after ++a → " + a);
        System.out.println();

        // 3. Compound Assignment Operators
        System.out.println("3. Compound Assignment");
        int x = 20;
        x += 5;    // same as x = x + 5
        System.out.println("x += 5  → " + x);      // 25
        x *= 2;    // same as x = x * 2
        System.out.println("x *= 2  → " + x);      // 50
        System.out.println();

        // 4. Comparison Operators
        System.out.println("4. Comparison Operators");
        System.out.println("a == b → " + (a == b));   // false
        System.out.println("a != b → " + (a != b));   // true
        System.out.println("a > b  → " + (a > b));    // true
        System.out.println("a <= 12 → " + (a <= 12)); // true
        System.out.println();

        // 5. Logical Operators
        System.out.println("5. Logical Operators");
        boolean p = true;
        boolean q = false;
        System.out.println("p && q → " + (p && q));   // false
        System.out.println("p || q → " + (p || q));   // true
        System.out.println("!p     → " + (!p));       // false
    }
}