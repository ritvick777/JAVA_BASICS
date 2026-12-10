import java.util.Scanner;
public class practice3 {
    public static void main(String[] args) {
        Scanner sc =  new Scanner (System.in);
        System.out.println("ENTER THE NUMBER:");
        int num = sc.nextInt();

        if (num > 0){
            System.out.println("POSITIVE");
        }else {
            System.out.println("NEGATIVE");
        }
        sc.close();
    }
}
