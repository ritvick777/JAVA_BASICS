import java.util.Scanner;

public class practice7 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("ENTER FIRST NUMBER:");
        int num1 = sc.nextInt();
        System.out.println("ENTER SECOND NUMBER:");
        int num2 = sc.nextInt();
        System.out.println("ENTER THIRD NUMBER:");
        int num3 = sc.nextInt();

        if (num1 > num2){
            if (num1 > num3){
                System.out.println("FIRST NUMBER IS GREATER");
            } else {
                System.out.println("THIRD NUMBER IS GREATER");
            }
        } else {
            if (num2 > num3){
                System.out.println("SECOND NUMBER IS GREATER");
            } else {
                System.out.println("THIRD NUMBER IS GREATER");
            }
        }
        sc.close();
    }
    
}