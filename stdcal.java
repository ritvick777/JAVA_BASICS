class calculator
{
    void calculate(int a,int b , int c){
        double d = (a+b+c)/3;
        int t = a+b+c;
        System.out.println("TOTAL OF 3 SUB: " +t );
        System.out.println("AVERAGE OF 3 SUB: " + d);
    }
    void calculate(int a,int b , int c, int e){
        int t = a+b+c+e;
        double d = (a+b+c+e)/4;
        System.out.println("TOTAL OF 4 SUB: " +t );
        System.out.println("AVERAGE OF 4 SUB: " + d);
    }
    void calculate(int a,int b , int c,int e,int f){
        int t = a+b+c+e+f;
        double d = (a+b+c+e+f)/5;
        System.out.println("TOTAL OF 5 SUB: " +t );
        System.out.println("AVERAGE OF 5 SUB: " + d);
    }
    
}
public class stdcal {
    public static void main(String[] args) {
        calculator c = new calculator();
        c.calculate(98,89,87);
        c.calculate(65, 78, 78, 84);
        c.calculate(56,32,47,54,98);
    }
    
}
