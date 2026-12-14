import java.util.Scanner;
public class mat_trans {
    public static void main(String[] args){
        Scanner sc =  new Scanner(System.in);
        System.out.print("ENTER THE ROWS :");
        int row = sc.nextInt();
        System.out.print("ENTER COLOUMN :");
        int col = sc.nextInt();
        int[][] arr = new int[row][col];
        int[][] tran = new int[col][row];
       
       
        for (int i=0;i<row;i++){
            for (int j = 0;j< col;j++){
                System.out.print("ENTER ["+ i +"]["+ j +"] :");
                arr[i][j] = sc.nextInt();
            }
        }

        System.out.println("______________BEFORE TRANSPOSE__________");

        for (int i=0;i<row;i++){
            for (int j = 0;j< col;j++){
                System.out.print(arr[i][j] + " ");
                 
            }
            System.out.println();
        }
        System.out.println("______________AFTER TRANSPOSE__________");


        for (int i=0;i<col;i++){
            for (int j = 0;j< row;j++){
                System.out.print(arr[j][i] + " ");
                 
            }
            System.out.println();
        }

        for (int i=0;i<row;i++){
            for (int j = 0;j< col;j++){
                tran[j][i] = arr[i][j];
               
            }
        }
        System.out.println("__________________________________________");


        for (int i=0;i<row;i++){
            for (int j = 0;j< col;j++){
                System.out.print(tran[i][j] + " ");
                 
            }
            System.out.println();
        }
        sc.close();


    }
}