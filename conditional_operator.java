import java.util.Scanner;
public class conditional_operator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("ENTER THE MARKS: ");
        int mark = sc.nextInt();

        String grade = (mark >= 35) ? "pass":"fail";

        System.out.println(grade);

        sc.close();
        
    }
}
