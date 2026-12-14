import java.util.Scanner;

public class diff_two {
    public static void main(String[] args){
        Scanner sc =  new Scanner(System.in);
        System.out.print("ENTER THE ROWS :");
        int row = sc.nextInt();
        System.out.print("ENTER COLOUMN :");
        int col = sc.nextInt();
        int[][] a = new int[row][col];
        int[][] b = new int[row][col];
        int[][] c = new int[row][col];
        
        for ( int j = 0; j < row;j++){
            for( int k = 0 ; k < col; k++){
                    System.out.print("ENTER ELEMENT["+ j +"]["+ k +"] FOR FIRST:");
                    a[j][k] = sc.nextInt();
            }
        }
        
        for ( int j = 0; j < row;j++){
            for( int k = 0 ; k < col; k++){
                    System.out.print("ENTER ELEMENT["+ j +"]["+ k +"] FOR SECOND:");
                    b[j][k] = sc.nextInt();
            }
        }
        System.out.println("DIFFERENCE OF THE TWO ARRAYS");
        


        
        for ( int j = 0; j < row;j++){
            for( int k = 0 ; k < col; k++){
                c[j][k] =a[j][k]-b[j][k];      
            }
        }
               
        for ( int j = 0; j < row;j++){
            for( int k = 0 ; k < col; k++){
                System.out.print(c[j][k] + " " );                                        
            }
            System.out.println();
        }
        sc.close();

    }
}
