public class butterfly {
    public static void main (String[] args){
        
        for (int i = 1;i<=4;i++){
            for(int p=1;p<=i;p++){
                System.out.print("*");
            }
            for (int q =1;q<=2*(4-i);q++){
                System.out.print(" ");
            }for (int r=1;r<=i;r++){
                System.out.print("*");
            }
            System.out.println();
        }

        for (int i = 3;i>=1;i--){
            for(int p=1;p<=i;p++){
                System.out.print("*");
            }
            for (int q =1;q<=2*(4-i);q++){
                System.out.print(" ");
            }for (int r=1;r<=i;r++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
