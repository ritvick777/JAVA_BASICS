
import java.util.Scanner;

public class calculator {

    static double kmToM(double value) {
        return value * 1000;
    }

    static double mToKm(double value) {
        return value / 1000;
    }

    static double mToCm(double value) {
        return value * 100;
    }

    static double cmToM(double value) {
        return value / 100;
    }

    static double cmToMm(double value) {
        return value * 10;
    }

    static double milesToKm(double value) {
        return value * 1.609;
    }

    static double inchesToCm(double value) {
        return value * 2.54;
    }

    static double feetToM(double value) {
        return value * 0.3048;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== LENGTH CONVERTER =====");
            System.out.println("1. KM to M");
            System.out.println("2. M to KM");
            System.out.println("3. M to CM");
            System.out.println("4. CM to M");
            System.out.println("5. CM to MM");
            System.out.println("6. Miles to KM");
            System.out.println("7. Inches to CM");
            System.out.println("8. Feet to M");
            System.out.println("9. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            if (choice == 9) {
                System.out.println("Thank you!");
                break;
            }

            if (choice < 1 || choice > 8) {
                System.out.println("Invalid choice!");
                continue;
            }

            System.out.print("Enter value: ");
            double value = sc.nextDouble();

            double result = 0;

            if (choice == 1) {
                result = kmToM(value);
            }
            else if (choice == 2) {
                result = mToKm(value);
            }
            else if (choice == 3) {
                result = mToCm(value);
            }
            else if (choice == 4) {
                result = cmToM(value);
            }
            else if (choice == 5) {
                result = cmToMm(value);
            }
            else if (choice == 6) {
                result = milesToKm(value);
            }
            else if (choice == 7) {
                result = inchesToCm(value);
            }
            else if (choice == 8) {
                result = feetToM(value);
            }

            System.out.println("Converted value: " + result);
        }

        sc.close();
    }
}
