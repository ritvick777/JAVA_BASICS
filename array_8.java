import java.util.Scanner;
public class array_8 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER THE ARRAY SIZE: ");
        int n = sc.nextInt();
        
        int[] arr = new int[n];
        System.out.println("ENTER THE " + n + "elements : ");
        for(int i = 0 ;i < n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("ARRAY ELEMENTS ARE : ");
        for ( int i = 0 ; i < n ; i++){
            System.out.println(arr[i]);
        }
        sc.close();

    }
}
