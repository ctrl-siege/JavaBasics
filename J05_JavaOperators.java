public class J05_JavaOperators {

    public static void main(String[] args) {

        int a = 10;
        int b = 3;

        /*
         ARITHMETIC OPERATORS
         Used to perform mathematical operations.
         
         +  Addition
         -  Subtraction
         *  Multiplication
         /  Division
         %  Modulus (remainder)

         */
        System.out.println("===== Arithmetic Operators =====");
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));
        System.out.println("a % b = " + (a % b));

        /*
        INCREMENT AND DECREMENT
        Work on one variable.
        
        ++ increases by 1
        -- decreases by 1

        */

        int num = 5;

        System.out.println("\nOriginal = " + num);

        System.out.println("num++ = " + (num++)); // Uses value first
        System.out.println("After num++ = " + num);

        System.out.println("++num = " + (++num)); // Adds first

        System.out.println("num-- = " + (num--));
        System.out.println("After num-- = " + num);

        System.out.println("--num = " + (--num));

        /*
         ASSIGNMENT OPERATORS
         Used to assign or update values.
        */

        int x = 5;

        System.out.println("\n===== Assignment Operators =====");

        x += 2; // x = x + 2
        System.out.println("x += 2 : " + x);

        x -= 1; // x = x - 1
        System.out.println("x -= 1 : " + x);

        x *= 3; // x = x * 3
        System.out.println("x *= 3 : " + x);

        x /= 2; // x = x / 2
        System.out.println("x /= 2 : " + x);

        x %= 4; // x = x % 4
        System.out.println("x %= 4 : " + x);

        /*

        COMPARISON OPERATORS
        Compare two values.
        The result is always true or false.

        */

        System.out.println("\n===== Comparison Operators =====");

        System.out.println("a == b : " + (a == b));
        System.out.println("a != b : " + (a != b));
        System.out.println("a > b  : " + (a > b));
        System.out.println("a < b  : " + (a < b));
        System.out.println("a >= b : " + (a >= b));
        System.out.println("a <= b : " + (a <= b));

        /*

        LOGICAL OPERATORS
        Used with boolean values.
         
        && = AND
        || = OR
        !  = NOT
        
        */
        boolean student = true;
        boolean paid = false;


        System.out.println("\n===== Logical Operators =====");

        System.out.println("student && paid = " + (student && paid));
        System.out.println("student || paid = " + (student || paid));
        System.out.println("!student = " + (!student));

        /*
        BITWISE OPERATORS
        Perform operations on binary numbers.
        
        &   AND
        |   OR
        <<  Left Shift
        >>  Right Shift

        */

        int m = 5; // Binary: 0101
        int n = 3; // Binary: 0011

        System.out.println("\n===== Bitwise Operators =====");

        System.out.println("m & n = " + (m & n));
        System.out.println("m | n = " + (m | n));
        System.out.println("m ^ n = " + (m ^ n));
        System.out.println("~m = " + (~m));
        System.out.println("m << 1 = " + (m << 1));
        System.out.println("m >> 1 = " + (m >> 1));
    }
}