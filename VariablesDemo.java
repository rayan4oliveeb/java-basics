public class VariablesDemo {

    // 1. Static (class) variable – belongs to the class
    static int staticCounter = 100;

    // 2. Instance (object) variable – each object has its own copy
    int instanceCounter = 500;

    public static void main(String[] args) {

        System.out.println("=== Java Variables & Scope ===\n");

        // 3. Local variables – declared inside a method
        int localVar = 10;
        System.out.println("Local variable inside main: " + localVar);

        // Accessing static variable (no object needed)
        System.out.println("Static variable (class level): " + staticCounter);

        // We cannot access instance variable directly from static context
        // System.out.println(instanceCounter); // ← this would give ERROR

        // Correct way: create an object first
        VariablesDemo obj1 = new VariablesDemo();
        VariablesDemo obj2 = new VariablesDemo();

        System.out.println("\n--- Instance Variables (each object has its own copy) ---");
        System.out.println("obj1.instanceCounter = " + obj1.instanceCounter); // 500
        System.out.println("obj2.instanceCounter = " + obj2.instanceCounter); // 500

        // Change one object's copy
        obj1.instanceCounter = 999;

        System.out.println("After changing obj1:");
        System.out.println("obj1.instanceCounter = " + obj1.instanceCounter); // 999
        System.out.println("obj2.instanceCounter = " + obj2.instanceCounter); // still 500

        // Static variable is shared by all objects
        System.out.println("\n--- Static Variable (shared by all objects) ---");
        System.out.println("Before: staticCounter = " + staticCounter);
        obj1.staticCounter = 888;        // changing through obj1
        System.out.println("After obj1 changes it: " + staticCounter);     // 888
        System.out.println("obj2 sees the same value: " + obj2.staticCounter); // 888

        // You can also access static variable directly with class name
        VariablesDemo.staticCounter = 1111;
        System.out.println("Final value using class name: " + VariablesDemo.staticCounter);
    }
}
