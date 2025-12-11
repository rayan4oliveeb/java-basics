public class DataTypes {
    public static void main(String[] args) {
        
        // 8 Primitive Data Types
        byte    age         = 27;
        short   year        = 2025;
        int     salary      = 50_000;          // _ for readability
        long    bigNumber   = 9_223_372_036_854_775_807L; // needs L
        
        float   price       = 19.99f;          // needs f
        double  pi          = 3.14159265359;
        
        char    grade       = 'A';
        char    symbol      = '@';
        
        boolean isStudent   = true;
        boolean isEmployed  = false;
        
        // Non-primitive (Reference type)
        String  name        = "Alex";

        // Printing everything
        System.out.println("=== Java Data Types Demo ===");
        System.out.println("byte    -> age       : " + age);
        System.out.println("short   -> year      : " + year);
        System.out.println("int     -> salary    : " + salary);
        System.out.println("long    -> bigNumber : " + bigNumber);
        System.out.println("float   -> price     : " + price);
        System.out.println("double  -> pi        : " + pi);
        System.out.println("char    -> grade     : " + grade);
        System.out.println("char    -> symbol    : " + symbol);
        System.out.println("boolean -> student   : " + isStudent);
        System.out.println("boolean -> employed  : " + isEmployed);
        System.out.println("String  -> name      : " + name);
    }
}