

public class J03_DataTypes {

    public static void main(String[] args) {

        // PRIMITIVE DATA TYPES

        // INTEGER DATA TYPES

        byte b = 100;
        short s = 30000;
        int i = 100000;
        long l = 5000000000L;


        // FLOATING-POINT DATA TYPES

        float f = 3.14f; // Float data types always have a f at the end
        double d = 19.99; // Double data types have a optional d at the end

        // OTHER PRIMITVE DATA TYPES

        char letter = 'A';

        boolean isJavaFun = true; // only stores true or false

        System.out.println("Primitive Data Types:");
        System.out.println(b);
        System.out.println(s);
        System.out.println(i);
        System.out.println(l);
        System.out.println(f);
        System.out.println(d);
        System.out.println(letter);
        System.out.println(isJavaFun);

        // NON-PRIMITIVE DATA TYPES

        String name = "Alice";

        System.out.println("\nNon-Primitive Data Types:");
        System.out.println(name);

        // COMBINING STRINGS

        String firstWord = "Rain";
        String secondWord = "bow";
        String compoundWord = firstWord+secondWord;
        System.out.println(compoundWord);

        int number = 1242;

        // Java converts primitive values to String when the value before them is a String

        // This prints 812428
        System.out.println("8"+number+8);
        
        // This prints 12508
        System.out.println(number+8+"8");

        // Converting Primitive to String
        String numberToString = Integer.toString(number);
        // Converting String to Primitive
        int StringtoNumber = Integer.parseInt(numberToString);

        // Both of the functions above are from the Wrapper Class

        /*
        WRAPPER CLASS
        This encapsulates a primitive daya type into a reference object

        byte -> Byte
        short -> Short
        int -> Integer
        long -> Long
        float -> Float
        double -> Double
        char -> Character
        boolean -> Boolean

        */
        // Capitalization

        String fullName = "Christina Dela Rosa";

        System.out.println("Full Name in uppercase: "+fullName.toUpperCase());
        System.out.println("Full Name in lowercase: "+fullName.toLowerCase());

        // Getting Length of a String

        int fullNameLength = fullName.length(); // This also counts white space
        System.out.println("The total characters in fullName is: "+fullNameLength);


        // Getting char value of a String

        char firstLetter = fullName.charAt(0); // index always starts at 0
        System.out.println("The first character in fullName is: "+firstLetter);



        // TYPE CASTING

        // Widening (Automatic)

        int num = 25;
        double converted = num;

        System.out.println("\nWidening Casting:");
        System.out.println(converted);

        // Narrowing (Manual)

        double price = 15.75;
        int wholeNumber = (int) price;

        System.out.println("\nNarrowing Casting:");
        System.out.println(wholeNumber);
    }
}