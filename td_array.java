import java.util.Scanner;
public class td_array {
    public static void main(String[] args){
        Scanner sc =  new Scanner(System.in);
        System.out.print("ENTER THE ROWS :");
        int row = sc.nextInt();
        System.out.print("ENTER COLOUMN :");
        int col = sc.nextInt();
        int[][] arr = new int[row][col];
        for (int i=0;i<row;i++){
            for (int j = 0;j< col;j++){
                System.out.print("ENTER ["+ i +"]["+ j +"] :");
                arr[i][j] = sc.nextInt();

            }

        }
        System.out.print("ARRAYELEMENTS :");
        for (int i=0;i<row;i++){
            for (int j = 0;j< col;j++){
                
                System.out.print(arr[i][j]+ " ");

            }
        }
        sc.close();    
    
    }
}
