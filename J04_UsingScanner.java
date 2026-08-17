
import java.util.Scanner;

public class J04_UsingScanner {
    
    public static void main(String[] args) {

    Scanner input = new Scanner(System.in);

    // Basic String input
    System.out.print("Enter your name: ");
    String name = input.nextLine();

    // Integer input
    System.out.print("Enter your age: ");
    int age = input.nextInt();

    // INPUT BUFFER FIX
    // nextInt() leaves the Enter/newline in the buffer.
    // This nextLine() consumes it.
    input.nextLine();

    // Full-line String input
    System.out.print("Enter your address: ");
    String address = input.nextLine();

    // Double input
    System.out.print("Enter your height: ");
    double height = input.nextDouble();

    // INPUT BUFFER FIX again
    input.nextLine();

    // Boolean input
    System.out.print("Are you a student? (true/false): ");
    boolean student = input.nextBoolean();

    // Output
    System.out.println("\n--- INFORMATION ---");
    System.out.println("Name: " + name);
    System.out.println("Age: " + age);
    System.out.println("Address: " + address);
    System.out.println("Height: " + height);
    System.out.println("Student: " + student);

    }
}