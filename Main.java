import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner userInput = new Scanner(System.in);

        System.out.println("Welcome To the guessing Number: Provide your name"); 
        String name = userInput.nextLine();

        int targetNumber = 101;
        int maxAttempts = 5;
        int attempts = 0;
        boolean hasWon = false;

        System.out.println("Hi " + name + ", you have " + maxAttempts + " chances to guess the number.");

        // Loop runs as long as the user hasn't reached the max attempts
        while (attempts < maxAttempts) {
            System.out.println("Guess the number (Attempt " + (attempts + 1) + " of " + maxAttempts + "):");
            int number = userInput.nextInt();
            
            attempts++; // Increase the attempt count by 1

            if(number == targetNumber){ 
                System.out.println(name + " Correct! You won in " + attempts + " attempt(s)!");
                hasWon = true;
                break; // Exits the loop immediately since they won
            } else if(number < targetNumber){
                System.out.println(name + " Too small!");
            } else {
                System.out.println(name + " Too big!");
            }
        }

        // Check if the game ended because they ran out of attempts
        if (!hasWon) {
            System.out.println("Game Over! Sorry " + name + ", you've used all " + maxAttempts + " attempts. The number was " + targetNumber + ".");
        }
        
        userInput.close(); // It's good practice to close the scanner when done
    }
}