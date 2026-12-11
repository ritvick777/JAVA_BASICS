import java.util.Scanner;

public class prime_numbers {
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        System.out.print(" enter the number: ");
        int n = sc.nextInt();
        boolean isprime = true;


        if (n <= 1 ){
            isprime = false;
        } else {
            for ( int i = 2;i < n ;i++){
                if (n%i == 0){
                    isprime = false;
                    break;
                }
            }
        }
        if (isprime){
            System.out.println(n + " is a prime number.");
        }else{
            System.out.println(n + " is not a prime number.");
        }
        sc.close();
    }
    

}
