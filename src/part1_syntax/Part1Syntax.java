package part1_syntax;

import java.util.Scanner;

/**
 * Part 1. Syntax
 * Demonstrates: variables, numeric operations, type casting,
 * String operations, I/O, and comment types.
 */
public class Part1Syntax {

    public static void main(String[] args) {

        // ==============================================================
        // Part 1.1 — Variables of different types
        // ==============================================================
        int     age       = 22;
        double  gpa       = 3.95;
        char    grade     = 'A';
        boolean isStudent = true;
        String  name      = "Arseniy";

        System.out.println("=== Part 1.1 — Variables ===");
        System.out.println("int     age       = " + age);
        System.out.println("double  gpa       = " + gpa);
        System.out.println("char    grade     = " + grade);
        System.out.println("boolean isStudent = " + isStudent);
        System.out.println("String  name      = " + name);

        // ==============================================================
        // Part 1.2 — Operations with Numbers and Type Casting
        // ==============================================================
        System.out.println("\n=== Part 1.2 — Number Operations & Type Casting ===");

        int a = 17, b = 5;

        System.out.println("a = " + a + ", b = " + b);
        System.out.println("Addition (+)        a + b = " + (a + b));         // 22
        System.out.println("Subtraction (-)     a - b = " + (a - b));         // 12
        System.out.println("Multiplication (*)  a * b = " + (a * b));         // 85
        System.out.println("Division (/)        a / b = " + (a / b));         // 3  (integer division)
        System.out.println("Module (%)          a % b = " + (a % b));         // 2

        // Increment
        int counter = 10;
        System.out.println("\ncounter = " + counter);
        counter++;
        System.out.println("After counter++ = " + counter);

        // Decrement
        counter--;
        System.out.println("After counter-- = " + counter);

        // Type casting
        double pi       = 3.14159;
        int    piInt  = (int) pi;       // double => int
        double ageDouble = age;            // int => double

        System.out.println("\nType Casting:");
        System.out.println("  (int) 3.14159        = " + piInt);
        System.out.println("  (double) " + age + "          = " + ageDouble);

        // ==============================================================
        // Part 1.3 — String Operations
        // ==============================================================
        System.out.println("\n=== Part 1.3 — String Operations ===");

        String s = "Hello, Java!";

        System.out.println("Original:          \"" + s + "\"");
        System.out.println("length():          "  + s.length());
        System.out.println("toUpperCase():     "  + s.toUpperCase());
        System.out.println("toLowerCase():     "  + s.toLowerCase());
        System.out.println("substring(0, 5):   "  + s.substring(0, 5));
        System.out.println("replace('l','L'):  "  + s.replace('l', 'L'));
        System.out.println("contains(\"Java\"):  "  + s.contains("Java"));
        System.out.println("startsWith(\"He\"):  " + s.startsWith("He"));
        System.out.println("indexOf('J'):      "  + s.indexOf('J'));
        System.out.println("charAt(8):         "  + s.charAt(8));
        System.out.println("trim(  spaces  ): \"" + "  spaces  ".trim() + "\"");
        System.out.println("equals check:      "  + s.equals("Hello, Java!"));

        // ==============================================================
        // Part 1.4 — Input / Output Operations
        // ==============================================================
        System.out.println("\n=== Part 1.4 — Input / Output ===");

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String inputName = scanner.nextLine();

        System.out.print("Enter your age:  ");
        int inputAge = Integer.parseInt(scanner.nextLine().trim());

        System.out.printf("Output via printf: Hello, %s! You are %d years old.%n",
                inputName, inputAge);

        // ==============================================================
        // Part 1.5 — Comment Types
        // ==============================================================

        // 1) Single-line comment: starts with //

        /*
         * 2) Multi-line comment: enclosed in /* ... *\/
         *    Can hold multiple lines.
         */

        /**
         * 3) Javadoc comment: used to generate HTML documentation.
         *    Supports tags like @param, @return, @author.
         */

        System.out.println("\n=== Part 1.5 — Comment Types ===");
        System.out.println("Three types demonstrated in source: single-line, multi-line, Javadoc.");

        // ==============================================================
        // Part 1.6 — Debugger  (screenshots attached in document)
        // ==============================================================
        System.out.println("\n=== Part 1.6 — Debugger ===");
        // Set a breakpoint on the next line in IntelliJ and run in Debug mode.
        int debugVal = a * b + counter;   // <-- breakpoint here
        System.out.println("debugVal = " + debugVal);
        System.out.println("See debugger screenshots in the assignment document.");

        scanner.close();
    }
}