import java.util.Scanner;
public class scanner_practice1 {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("CAR NAME: ");
        String car = sc.nextLine();

        System.out.println("CAR MODEL: ");
        String model = sc.nextLine();

        System.out.println("CAR PRICE: ");      
        long price = sc.nextLong();

        System.out.println("CAR NAME: " + car);
        System.out.println("CAR MODEL: " + model);
        System.out.println("CAR PRICE: " + price);
        sc.close();
    }
}
