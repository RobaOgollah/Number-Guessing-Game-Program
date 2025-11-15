import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main (String[] args){
        //Number guessing Game
        Random random= new Random();
        Scanner scanner= new Scanner(System.in);

        int guess;
        int attempts=0;
        int min=1;
        int max=100;
        System.out.println("Number Guessing Game");
        System.out.print("Enter the minimum number: ");
        min=scanner.nextInt();
        System.out.print("Enter the maximum number: ");
        max=scanner.nextInt();

        int randomNumber = random.nextInt(min,max + 1);

        System.out.printf("Guess a number between %d-%d\n",min,max);

        do{
            System.out.print("Enter a guess: ");
            guess = scanner.nextInt();
            attempts++;
            if(guess < randomNumber){
                System.out.println("TOO LOW! Try again!!");
            }else if (guess> randomNumber){
                System.out.println("TOO HIGH! Try again!!");
            }
            else {
                System.out.println("CORRECT! The number was "+ randomNumber);
                System.out.println("Number of attempts " +attempts);
            }
        } while (guess != randomNumber);

        scanner.close();
    }
}
