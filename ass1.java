import java.util.Random;
import java.util.Scanner;

import javax.security.sasl.RealmChoiceCallback;

public static void main(String[] args) {
Scanner userinput = new Scanner(System.in);
Random random = new Random();
int numbertoGuess = random.nextInt(); 
int userguess = 0;   
 System.out.println("Welcome user! Please enter your name to continue!");
 String name = userinput.nextLine();
 System.out.print( name  +  "Kindly enter your age to continue");
 int age = userinput.nextInt();
 if (age <=17); {
    System.out.println("You're not eliglble for this game, to continue you must be 18yrs and above");
    return;
}else{
   System.out.println("you're eliglble");
}
 System.out.println("guess the number between 1 and 200:");
 System.out.println("you have " + maxAttempts +" attempts.");
 while (attempts<maxAttempts) {
    System.out.println("Enter your guess:");
    userguess = userinput.nextInt();
}