public class J01_IntroductionToJava {

    public static void main(String[] args) {


        // Hello World
        System.out.println("Hello, World!");


        // STATEMENT
        // A statement is a complete instruction that ends with a semicolon (;)

        int age = 18;                 // Variable declaration statement
        System.out.println(age);      // Method call statement

        // BLOCK
        // A block is a group of statements enclosed in { }

        {
            int number = 10;
            System.out.println("Inside the block: " + number);
        }


        // IDENTIFIERS
        // Identifiers are names given to variables, methods, classes, etc.
        
        // Rules:
         
        /*
        1. Can contain letters, digits, _ and $
        2. Cannot start with a digit.
        3. White space is not allowed.
        4. Cannot be a Java keyword.
        5. Java is case-sensitive.
        */

        int studentAge = 20;      // Valid identifier
        // int 1studentAge = 20; is not valid
        String firstName = "John"; // Valid identifier
        // String first Name = "John"; is not valid


        System.out.println(studentAge);
        System.out.println(firstName);

        // COMMENT

        // This is a SINGLE COMMENT

        /*
        This is a MULTILINE COMMENT
        Where you can make multiple lines of comments
        */

    }
}