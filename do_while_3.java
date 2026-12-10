import java.util.Scanner;

public class do_while_3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("---MENU---");
            System.out.println("1.__________");
            System.out.println("1.__________");
            System.out.println("1.__________");
            System.out.println("1.__________");
            System.out.println("1.__________");
            System.out.println("1.__________");
            System.out.println("1.__________");
            System.out.println("1.__________");
            System.out.println("1.__________");
            System.out.println("1.__________");
            System.out.println("1.__________");

            choice = sc.nextInt();

        }
        while(choice != 0);
        System.out.println("----PROGRAM EXITED-----");
        sc.close();
        
    }
}
