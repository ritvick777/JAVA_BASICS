import java.util.Scanner;
public class exception_4{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double balance = sc.nextDouble();
        double withdrawal = sc.nextDouble();

        try{
            if(withdrawal > balance || withdrawal <= 0){
                throw new Exception("Insufficient balance");
            }
            balance = balance - withdrawal;
            System.out.println("Wihdrawal Amount:" + withdrawal);
            System.out.println("Balance Amount:" + balance);  
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}