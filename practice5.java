import java.util.Scanner;
public class practice5 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("ENTER THE AGE:");
        int age = sc.nextInt();

        System.out.println("ARE YOU A CITIZEN? ");
        boolean citizen = sc.nextBoolean();


        if (age >= 18){
            System.out.println("ELIGIBLE TO VOTE");
            if (citizen == true){
                System.out.println("YOU CAN VOTE");
            } else {
                System.out.println("YOU CANNOT VOTE");
            }
        }else {
            System.out.println("NOT ELIGIBLE TO VOTE");
        }
        sc.close(); 
    }
}

