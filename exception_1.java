public class exception_1 {
    public static void main(String[] args){
        int[] numbers = {10,20,30};
        try{
            int result = 10/2;
            System.out.println(numbers[10]);
        }
        catch(ArithmeticException e){
            System.out.println("CANNOT DIVIDE BY 0");
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("INVALID ARRAY INDEX");
        }
        System.out.println("Program completed");
    }
}
