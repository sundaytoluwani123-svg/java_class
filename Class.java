import java.util.Scanner;

public class Class {
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        System.out.println("Welcome to the guessing game! Provide your name:");
        String name = userInput.nextLine();

        System.out.println("Hi " + name + ", you have 5 chances to guess the number!");

        // This loop runs exactly 5 times, counting from 1 to 5
        for (int attempt = 1; attempt <= 5; attempt++) {
            System.out.println("You hava only 5 attempt " + attempt + " - Guess the number:");
            int number = userInput.nextInt();

            if (number == 101) {
                System.out.println("Correct! You win, " + name + "!");
                return; // This instantly stops the program because they won!
            } else if (number < 101) {
                System.out.println("Too small!");
            } else {
                System.out.println("Too big!");
            }
        }

        System.out.println("Game Over! You used all 5 guesses. The number was 101.");
    }

}