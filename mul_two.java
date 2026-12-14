import java.util.Scanner;

public class mul_two {
    public static void main(String[] args){
        Scanner sc =  new Scanner(System.in);
        System.out.print("ENTER THE ROWS FOR MAT1 :");
        int row1 = sc.nextInt();
        System.out.print("ENTER COLOUMN FOR MAT1:");
        int col2 = sc.nextInt();
        System.out.print("ENTER THE ROWS FOR MAT2 :");
        int row2 = sc.nextInt();
        System.out.print("ENTER COLOUMN FOR MAT2:");
        int col1 = sc.nextInt();
        int[][] a = new int[row1][col1];
        int[][] b = new int[row2][col2];
        
        if (row2 != col1){
            System.out.println("MATRIX MULTIPLICATION NOT POSSIBLE.");
        }
        else{
            int[][] c = new int[row1][col2];
        }
        
        for ( int j = 0; j < row1;j++){
            for( int k = 0 ; k < col1; k++){
                    System.out.print("ENTER ELEMENT["+ j +"]["+ k +"] FOR FIRST:");
                    a[j][k] = sc.nextInt();
            }
        }
        
        for ( int j = 0; j < row2;j++){
            for( int k = 0 ; k < col2; k++){
                    System.out.print("ENTER ELEMENT["+ j +"]["+ k +"] FOR SECOND:");
                    b[j][k] = sc.nextInt();
            }
        }

        for ( int i = 0; i < row1; i++){
            for ( int j = 0; j < col2;j++){
                c[i][j] = 0;
                for( int k = 0 ; k < col1; k++){
                    c[i][j] += a[i][k] * b[k][j];

                }
            }
        }

        for ( int j = 0; j < row1;j++){
            for( int k = 0 ; k < col2; k++){
                System.out.print(c[j][k] + " " );                                        
            }
            System.out.println();
        }
        sc.close();

        System.out.println("MATRIX MULTIPLICATION :");


    }
}