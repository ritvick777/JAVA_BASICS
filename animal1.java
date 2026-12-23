abstract class animal{
    abstract void sound();

}
class dog extends animal {
    @Override
    void sound(){
        System.out.println("DOG BARKS!!!!");
    }  
}

class cat extends animal{
    @Override 
    void sound(){
        System.out.println("CAT MEOW!!!!");
    }
}

public class animal1{
    public static void main(String[] args) {
        dog d = new dog();
        cat c = new cat();
        c.sound();
        d.sound();
    }
}

