class vehicle1{
    void start(){
        System.out.println("vehicle start____________________");
    }
}
class bike extends vehicle1{
    @Override
    void start(){
        System.out.println("bike start___________");
    }
}
class car extends vehicle1{
    @Override
    void start(){
        System.out.println("car start__________");
    }
}
class bus extends vehicle1{
    @Override
    void start(){
        System.out.println("bus start________________");
    }
}
public class sys {
    public static void main(String[] args) {
        vehicle1 v = new bike();
        v.start();
        vehicle1 b = new bus();
        b.start();
        
    }
    
}
