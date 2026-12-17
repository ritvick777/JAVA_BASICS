import java.util.Scanner;
import java.util.Random;

class guessing_game {

    static void guessingGame() {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int number = rand.nextInt(100) + 1;
        int guess;

        System.out.println("Guess a number between 1 and 100");

        do {
            System.out.print("Enter your guess: ");
            guess = sc.nextInt();

            if (guess > number) {
                System.out.println("Too High!");
            }
            else if (guess < number) {
                System.out.println("Too Low!");
            }
            else {
                System.out.println("Correct! You Won!");
            }

        } while (guess != number);
    }

    public static void main(String[] args) {
        guessingGame();
    }
}