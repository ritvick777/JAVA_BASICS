public 
class lcm {
    public static void main(String[] args) {
        int a = 10, b = 18;
        int i = 1;

        while (true) {
            if (i % a == 0 && i % b == 0) {
                System.out.println(i);
                break;
            }
            i++;
        }
    }
}
 
    

