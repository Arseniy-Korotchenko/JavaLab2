package part2_dialog;

import java.util.Scanner;

/**
 * Part 2. Dialog
 * Interactive chatbot: collects personal info from the user
 * and prints a formatted summary. Demonstrates String methods
 * contains(), startsWith(), indexOf().
 */
public class Part2Dialog {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("==========================================");
        System.out.println("       Welcome to PersonalBot 1.0        ");
        System.out.println("==========================================");
        System.out.println("I'll ask you 10 questions. Let's go!\n");

        // --- Input 1: First name (String) ---
        System.out.print("[1/10] What is your first name?\n> ");
        String firstName = sc.nextLine();

        // --- Input 2: Last name (String) ---
        System.out.print("[2/10] And your last name?\n> ");
        String lastName = sc.nextLine();

        // --- Input 3: Age (int) ---
        System.out.print("[3/10] How old are you? (whole number)\n> ");
        int age = Integer.parseInt(sc.nextLine());

        // --- Input 4: City (String) ---
        System.out.print("[4/10] Which city do you live in?\n> ");
        String city = sc.nextLine();

        // --- Input 5: Country (String) ---
        System.out.print("[5/10] And which country?\n> ");
        String country = sc.nextLine();

        // --- Input 6: Is student? (boolean via String) ---
        System.out.print("[6/10] Are you currently a student? (yes / no)\n> ");
        String studentRaw = sc.nextLine().toLowerCase();
        boolean isStudent = studentRaw.equals("yes") || studentRaw.equals("y");

        // --- Input 7: GPA / average score (double) ---
        System.out.print("[7/10] What is your GPA or average grade? (e.g. 3.75)\n> ");
        double gpa = Double.parseDouble(sc.nextLine());

        // --- Input 8: Favourite programming language (String) ---
        System.out.print("[8/10] What is your favourite programming language?\n> ");
        String favLang = sc.nextLine();

        // --- Input 9: Years of IT experience (int) ---
        System.out.print("[9/10] How many years of IT experience do you have? (0 if none)\n> ");
        int experience = Integer.parseInt(sc.nextLine());

        // --- Input 10: Career goal (String) ---
        System.out.print("[10/10] Describe your main career goal in one sentence.\n> ");
        String careerGoal = sc.nextLine();

        // ==============================================================
        // String Operations: contains(), startsWith(), indexOf()
        // ==============================================================
        String fullName    = firstName + " " + lastName;
        String goalLower   = careerGoal.toLowerCase();
        String langLower   = favLang.toLowerCase();

        boolean isJavaFan   = langLower.contains("java");           // contains()
        boolean nameStartsA = firstName.startsWith("A");             // startsWith()
        int     dataIndex   = goalLower.indexOf("data");             // indexOf()
        boolean mentionsData = dataIndex != -1;

        // ==============================================================
        // Summary
        // ==============================================================
        System.out.println("\n==========================================");
        System.out.println(" SUMMARY FOR: " + fullName.toUpperCase());
        System.out.println("==========================================");
        System.out.printf("  Full Name   : %s%n", fullName);
        System.out.printf("  Age         : %d%n", age);
        System.out.printf("  Location    : %s, %s%n", city, country);
        System.out.printf("  Student     : %s%n", isStudent ? "Yes" : "No");
        System.out.printf("  GPA         : %.2f%n", gpa);
        System.out.printf("  Fav. Lang   : %s%n", favLang);
        System.out.printf("  IT Exp.     : %d year(s)%n", experience);
        System.out.printf("  Career Goal : %s%n", careerGoal);

        // ==============================================================
        // Chatbot reactions
        // ==============================================================
        System.out.println("\n--- Bot Insights ---");

        // contains()
        if (isJavaFan) {
            System.out.println("Java fan detected!");
        } else {
            System.out.println(favLang + " is OK...");
        }

        // startsWith()
        if (nameStartsA) {
            System.out.println("Your name starts with 'A' — just like 'Achiever'!");
        }

        // indexOf()
        if (mentionsData) {
            System.out.println("Your goal mentions 'data' (position " + dataIndex + "). "
                    + "Data is the new oil — good call!");
        } else {
            System.out.println("No mention of 'data' in your goal. "
                    + "Still, any clear goal beats none.");
        }

        // Age insight
        if (age < 25) {
            System.out.println("At " + age + ", time is your biggest asset. Use it.");
        } else {
            System.out.println("At " + age + ", experience speaks louder than credentials.");
        }

        // GPA insight
        if (gpa >= 3.5) {
            System.out.println("GPA " + String.format("%.2f", gpa) + " — impressive academic performance!");
        }

        System.out.println("\nThanks, " + firstName + "! Best of luck on your journey 🚀");
        sc.close();
    }
}