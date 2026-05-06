import java.util.*;



public class Hello {
    public static void main(String[] args) {
        
    
    Scanner scanner = new Scanner(System.in);
    System.out.println("Enter your acct Bal here");
    int userInput = scanner.nextInt();
    

    if(userInput < 4000) {
        System.out.println("The money is small;");
    }else if (userInput >= 4000 && userInput <= 7000){
        System.out.println("The Money is increasing");
    }else{
        System.out.println("end");
    }
    scanner.close();

} 

}
