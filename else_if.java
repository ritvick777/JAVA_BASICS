import java.util.Scanner;
public class else_if {
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        System.out.println("ENETER THE MARKS:");
        int marks = sc.nextInt();

        if (marks >= 90 && marks <= 100){
            System.out.println("GRADE A");
        } else if (marks >= 80){
            System.out.println("GRADE B"); 
        } else if (marks >= 70){
            System.out.println("GRADE C"); 
        } else if (marks >= 60){
            System.out.println("GRADE D"); 
        } else {
            System.out.println("GRADE F");
        }
        sc.close();
    }
}
