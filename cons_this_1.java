public class cons_this_1 {
    String name = "IZUKU MIDORIYA";

    void display(){
        System.out.println(name);
    }

    void show( cons_this_1 s){
        s.display();
    }
    void calDisplay(){
        show(this);
    }

    public static void main(String[] args){
        cons_this_1 s1 = new cons_this_1();
        
        s1.calDisplay();
    }
}
