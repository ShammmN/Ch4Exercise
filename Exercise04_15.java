/*
* Name: Exercise04_15
* Purpose: Write a program that reads a letter and displays its corresponding digit.
* Programmer: Sham Nemer
* Date: 9 / 3 / 2025
*/ 
// Import the Scanner class to get user input
import java.util.Scanner;
// Create the main class
public class Exercise04_15 {
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        System.out.println("Please enter a letter: ");
// Assigning the user input to a variable and making it a chacater and uppercase so it is easy to compare
        Character userLetter = userInput.next().toUpperCase().charAt(0);

// Testing if the users letter is a part of the group of letter corresponding to each number then outputting the corresponding number to that letter
        if (userLetter == 'A' || userLetter == 'B' ||  userLetter == 'C'){ 
            System.out.println("The corresponding number to " + userLetter + " is " + "2");
        }
        else if (userLetter == 'D' || userLetter == 'E' ||  userLetter == 'F'){ 
            System.out.println("The corresponding number to " + userLetter + " is " + "3");
        }
        else if (userLetter == 'G' || userLetter == 'H' ||  userLetter == 'I'){ 
            System.out.println("The corresponding number to " + userLetter + " is " + "4");
        }
        else if (userLetter == 'J' || userLetter == 'K' ||  userLetter == 'L'){ 
            System.out.println("The corresponding number to " + userLetter + " is " + "5");
        }
        else if (userLetter == 'M' || userLetter == 'N' ||  userLetter == 'O'){ 
            System.out.println("The corresponding number to " + userLetter + " is " + "6");
        }
        else if (userLetter == 'P' || userLetter == 'Q' ||  userLetter == 'R' ||  userLetter == 'S'){ 
            System.out.println("The corresponding number to " + userLetter + " is "+ "7");
        }
        else if (userLetter == 'T' || userLetter == 'U' ||  userLetter == 'V'){ 
            System.out.println("The corresponding number to " + userLetter + " is " + "8");
        }
        else if (userLetter == 'W' || userLetter == 'X' ||  userLetter == 'Y' ||  userLetter == 'Z'){ 
            System.out.println("The corresponding number to " + userLetter + " is " + "9");
        }
    }
}

