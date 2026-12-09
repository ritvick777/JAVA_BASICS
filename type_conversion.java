public class type_conversion {
    public static void main(String[] args){
        // Implicit type conversion
        byte a = 10;
        float b = a;
        System.out.println(a);
        System.out.println(b);

        // Explicit type conversion
        double c = 95.56561654611616546;
        int d = (int) c;
        float e = (float) c;
        System.out.println(c);
        System.out.println(d);
        System.out.println(e);
    }
    
}
