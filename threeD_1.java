import java.util.Scanner;
public class threeD_1 {
    public static void main(String[] args){
        Scanner sc =  new Scanner(System.in);
        System.out.print("ENTER THE SECTION :");
        int sec = sc.nextInt();
        System.out.print("ENTER THE ROWS :");
        int row = sc.nextInt();
        System.out.print("ENTER COLOUMN :");
        int col = sc.nextInt();
        int[][][] arr = new int[sec][row][col];
        for ( int i = 0; i < sec; i++){
            for ( int j = 0; j < row;j++){
                for( int k = 0 ; k < col; k++){
                    System.out.print("ENTER ["+ i +"]["+ j +"]["+ k +"] :");
                    arr[i][j][k] = sc.nextInt();
                }
            }
        }

        for ( int i = 0; i < sec; i++){
            for ( int j = 0; j < row;j++){
                for( int k = 0 ; k < col; k++){
                    System.out.print(arr[i][j][k] + " ");
                }
                System.out.println();
            }
            System.out.println("NEXT BLOCK");
        }
        sc.close();

            

       
       
    }
}

