import java.util.Scanner;
public class sum_three {
    public static void main(String[] args){
        Scanner sc =  new Scanner(System.in);
        System.out.print("ENTER THE SECTION :");
        int sec = sc.nextInt();
        System.out.print("ENTER THE ROWS :");
        int row = sc.nextInt();
        System.out.print("ENTER COLOUMN :");
        int col = sc.nextInt();
        int[][][] a = new int[sec][row][col];
        int[][][] b = new int[sec][row][col];
        for ( int i = 0; i < sec; i++){
            for ( int j = 0; j < row;j++){
                for( int k = 0 ; k < col; k++){
                    System.out.print("ENTER ELEMENT["+ i +"]["+ j +"]["+ k +"] FOR FIRST:");
                    a[i][j][k] = sc.nextInt();
                }
            }
        }
        for ( int i = 0; i < sec; i++){
            for ( int j = 0; j < row;j++){
                for( int k = 0 ; k < col; k++){
                    System.out.print("ENTER ELEMENT["+ i +"]["+ j +"]["+ k +"] FOR SECOND:");
                    b[i][j][k] = sc.nextInt();
                }
            }
        }
        System.out.println("SUM OF THE TWO ARRAYS");
        int [][][] c = new int[sec][row][col];


        for ( int i = 0; i < sec; i++){
            for ( int j = 0; j < row;j++){
                for( int k = 0 ; k < col; k++){

                    System.out.print(a[i][j][k]+b[i][j][k] + " " );
                    c[i][j][k] =a[i][j][k]+b[i][j][k];
                    
                }
                System.out.println();
            }
            System.out.println("NEXT BLOCK");
        }

        for ( int i = 0; i < sec; i++){
            for ( int j = 0; j < row;j++){
                for( int k = 0 ; k < col; k++){

                    System.out.print(c[i][j][k] + " " );
                    
                    
                }
                System.out.println();
            }
            System.out.println("NEXT BLOCK");
        }


        sc.close();

    }
}

