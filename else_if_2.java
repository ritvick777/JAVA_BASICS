import java.util.Scanner;
public class else_if_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER THE UNITS CONSUMED:");
        int units = sc.nextInt();
        double bill;
         if (units < 0){
            System.out.println("INVALID INPUT");
         } else if (units <= 100){
            bill = units * 1.5;
            System.out.println("BILL AMOUNT: " + bill);
        } else if (units <= 200){
            bill = units * 2.5;
            System.out.println("BILL AMOUNT: " + bill);
        } else if (units <= 300){
            bill = units * 3.5;
            System.out.println("BILL AMOUNT: " + bill);
        } else {
            bill = units * 4.5;
            System.out.println("BILL AMOUNT: " + bill);
        }
        sc.close();
    }

}
