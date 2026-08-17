public class J02_PrintingStatements {

    public static void main(String[] args) {


        // print()
        // Does NOT move to a new line.

        System.out.print("Hello ");
        System.out.print("World!");

        System.out.println();

        // You can use an escape sequence to print a new line or /n

        System.out.print("Hello\n");
        System.out.print("World!\n");

        // println()
        // Prints then moves to the next line.

        System.out.println("Java");
        System.out.println("Programming");

        // printf()
        // Prints formatted output.

        String name = "Maria";
        int age = 20;
        double grade = 95.50;

        System.out.printf("Name: %s%n", name);
        System.out.printf("Age: %d%n", age);
        System.out.printf("Grade: %.2f%n", grade);

        // Formatting examples

        /*
        Integer: %d
        Decimal: %f or %.nf where n is the number of decimals
        Character: %c
        Boolean: %b
        String: %s
        */
       
        System.out.printf("Integer: %d%n", 100);
        System.out.printf("Decimal: %.3f%n", 3.14159);
        System.out.printf("Character: %c%n", 'A');
        System.out.printf("Boolean: %b%n", true);
        System.out.printf("String: %s%n", "Java");
    }
}