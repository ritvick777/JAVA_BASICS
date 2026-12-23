class inherit {
    String clg = " NGP ";
    void display(){
        System.out.println(clg);
    }
}

class std extends inherit{

}
class teacher extends inherit{

} 

public class inherit1{
    public static void main(String[] args) {
        std s = new std();
        teacher t = new teacher();
        s.display();
        t.display();
    }
}