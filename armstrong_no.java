import java.util.Scanner;

public class armstrong_no {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER THE NUMBER: ");
        int n = sc.nextInt();
        int m =n;
        int sum =0;

        while (m >0){
            int digit = m % 10;
            sum = sum + digit * digit * digit;
            m = m / 10;
        }
        System.out.println(sum);

        if (sum == n){
            System.out.println("ARMSTRNG NUMBR");
        }else{
            System.out.println("NOT ARMSTRONG NUMBER");
        }
        sc.close();
    }
}
