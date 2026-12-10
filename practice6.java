import java.util.Scanner;
public class practice6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("ENTER THE FIRST NUMBER:");
        int num1 = sc.nextInt();

        System.out.println("ENTER THE SECOND NUMBER:");
        int num2 = sc.nextInt();

        if (num1 > num2){
            System.out.println("FIRST NUMBER IS GREATER");
        } else {
            System.out.println("SECOND NUMBER IS GREATER");
        }
        sc.close();
    }
}
