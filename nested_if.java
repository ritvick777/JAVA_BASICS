import java.util.Scanner;
public class nested_if {
    public static void main(String[] args){

        Scanner sc =  new Scanner(System.in);

        System.out.println("ENTER THE MARKS:");
        int marks = sc.nextInt();

        if (marks >50){
            System.out.println("PASS");
            if (marks >75){
                System.out.println("DISTINCTION");

            }else{
                System.out.println("NOT DISTINCTION");
            }
        }else{
            System.out.println("FAIL");
        }
        sc.close();
    }
}
