class encaps2 {
    private final int mark = 90;
    
    public void display(){
        System.out.println("MARK: " + mark);
    }
}
public class prv {
    public static void main(String[] args) {
        encaps2 s1 = new encaps2();
        s1.display();
    }
}
