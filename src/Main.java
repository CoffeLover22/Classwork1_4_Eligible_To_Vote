//Name: Joseph Grant IV
//Date: 4/19/2026
//Description: Classwork1_4

//step1: import my scanner
import java.util.*;

public class Main {

    public static void main(String[] args) {

        //My code goes here!!!!

        //Step2: create my input object!!!!!!
        Scanner input = new Scanner(System.in);

        //Step3: Declare my variable
        int age;
        String usersResponse = "";

        try {
            //step4: prompt/ASK for input!!!!
            System.out.print("Enter your age: ");
            age = input.nextInt();
            input.nextLine();

            //step4(a): Determine IF eligible to vote!!!!
            if (age >= 18) {
                System.out.println("You are eligible to vote!");

                //Ask if user wants to proceed
                System.out.print("Would you like to register to vote? (Yes/No): ");
                usersResponse = input.nextLine();

                // Check user's response using compareToIgnoreCase
                if (usersResponse.compareToIgnoreCase("Yes") == 0) {

                //Welcome message
                    System.out.println("Great let's get started!");

                    // Prompt for user information
                    System.out.print("Enter your first name: ");
                    String firstName = input.nextLine();

                    System.out.print("Enter your last name: ");
                    String lastName = input.nextLine();

                    System.out.print("Enter your address: ");
                    String address = input.nextLine();

                    //Display confirmation
                    System.out.println("=== REGISTRATION COMPLETE ===");
                    System.out.println("First name: " + firstName);
                    System.out.println("Last name: " + lastName);
                    System.out.println("Age: " + age);
                    System.out.println("Address: " + address);
                    System.out.println("Status: Registered Voter");

                } else if (usersResponse.compareToIgnoreCase("No") == 0) {

                    //If user says No
                    System.out.println("Goodbye! Have a nice day!");

                } else {
                    //Invalid response
                    System.out.println("Invalid input! Please answer Yes or No.");
                }

            } else {
                // User is not eligible to vote
                System.out.println("Sorry, you are not eligible to vote!");
                System.out.println("You must be 18 or older to vote.");
            }

        } // end try

        //Step5: SECURE MY CODE!!!!
        catch (InputMismatchException e) {
            System.out.println("This is Joseph. You entered bad data");
            System.out.println("Error: Please enter a valid number for age.");

        } //end catch

        //close input
        input.close();

    } //end main

} // end of bracket