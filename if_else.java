import java.util.Scanner;

public class if_else {
    public static void main(String[] args){

        Scanner sc =  new Scanner(System.in);
        
        System.out.println("ENTER THE MARKS:");
        int marks = sc.nextInt();

        if (marks >50){
            System.out.println("PASS");
        } else {
            System.out.println("FAIL");
        }
        sc.close();
    }
}
