import java.util.Scanner;
public class practice9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("ENTER THE PURCHASE AMOUNT:");
        double purchase = sc.nextDouble();
        System.out.println("AMOUNT OF PURCHASE: " + purchase);

        System.out.println("DO YOU HAVE PREMIUM MEMBERSHIP? (true/false)");
        String membership = sc.next();
        double dis1 = purchase * 20 / 100;
        double dis2 = purchase * 10 / 100;
        double dis3 = purchase * 5 / 100;
        if (membership == "true" && purchase > 5000 ){
            System.out.println("DISCOUNT: " + dis1);
            System.out.println("TOTAL AMOUNT: " + (purchase - dis1));
        }else if (membership == "false" && purchase < 5000){
            System.out.println("DISCOUNT: " + dis2);
            System.out.println("TOTAL AMOUNT: " + (purchase - dis2));
        }else if (membership == "false" && purchase > 5000){
            System.out.println("DISCOUNT: " + dis3);
            System.out.println("TOTAL AMOUNT: " + (purchase - dis3));
        }else if (membership == "false" && purchase < 5000){
            System.out.println("DISCOUNT: 0");
            System.out.println("TOTAL AMOUNT: " + purchase);
        }

        sc.close();

    }

}
